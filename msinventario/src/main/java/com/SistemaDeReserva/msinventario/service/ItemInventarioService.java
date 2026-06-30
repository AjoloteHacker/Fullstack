package com.SistemaDeReserva.msinventario.service;
import com.SistemaDeReserva.msinventario.dto.*;
import com.SistemaDeReserva.msinventario.exception.ItemNotFoundException;
import com.SistemaDeReserva.msinventario.model.ItemInventario;
import com.SistemaDeReserva.msinventario.repository.ItemInventarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemInventarioService {

    private final ItemInventarioRepository repo;

    public List<ItemResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los items del inventario");
        List<ItemResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total items encontrados: {}", result.size());
        return result;
    }

    public ItemResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo item por ID: {}", id);
        ItemResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id)));
        log.info("Item encontrado: {}", result.getIdItem());
        return result;
    }

    public List<ItemResponseDTO> stockBajo() {
        log.info("Obteniendo items con stock bajo");
        List<ItemResponseDTO> result = repo.findStockBajo().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Items con stock bajo: {}", result.size());
        return result;
    }

    public ItemResponseDTO crear(ItemRequestDTO dto) {
        log.info("Creando item inventario: {}", dto.getNombre());
        ItemInventario i = ItemInventario.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .cantidad(dto.getCantidad())
                .unidad(dto.getUnidad())
                .stockMinimo(dto.getStockMinimo())
                .build();
        ItemResponseDTO result = toDTO(repo.save(i));
        log.info("Item inventario creado con ID: {}", result.getIdItem());
        return result;
    }

    public ItemResponseDTO actualizar(Long id, ItemRequestDTO dto) {
        log.info("Actualizando item inventario ID: {}", id);
        ItemInventario i = repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
        i.setNombre(dto.getNombre());
        i.setDescripcion(dto.getDescripcion());
        i.setCantidad(dto.getCantidad());
        i.setUnidad(dto.getUnidad());
        i.setStockMinimo(dto.getStockMinimo());
        ItemResponseDTO result = toDTO(repo.save(i));
        log.info("Item inventario actualizado con ID: {}", result.getIdItem());
        return result;
    }

    public ItemResponseDTO ajustarCantidad(Long id, Integer cantidad) {
        log.info("Ajustando cantidad item ID: {} en {}", id, cantidad);
        ItemInventario i = repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
        int nuevaCantidad = i.getCantidad() + cantidad;
        if (nuevaCantidad < 0) {
            throw new IllegalArgumentException("Stock insuficiente. Stock actual: " + i.getCantidad() + ", ajuste solicitado: " + cantidad);
        }
        i.setCantidad(nuevaCantidad);
        ItemResponseDTO result = toDTO(repo.save(i));
        log.info("Cantidad ajustada para item ID: {}. Nueva cantidad: {}", id, nuevaCantidad);
        return result;
    }

    public void eliminar(Long id) {
        log.info("Eliminando item inventario ID: {}", id);
        repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
        repo.deleteById(id);
        log.info("Item inventario ID: {} eliminado correctamente", id);
    }

    private ItemResponseDTO toDTO(ItemInventario i) {
        return ItemResponseDTO.builder()
                .idItem(i.getIdItem())
                .nombre(i.getNombre())
                .descripcion(i.getDescripcion())
                .cantidad(i.getCantidad())
                .unidad(i.getUnidad())
                .stockMinimo(i.getStockMinimo())
                .stockBajo(i.getCantidad() <= i.getStockMinimo())
                .build();
    }
}
