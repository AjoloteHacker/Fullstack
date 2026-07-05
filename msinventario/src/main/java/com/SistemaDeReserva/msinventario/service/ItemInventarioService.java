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

/**
 * Servicio de Negocio - ItemInventarioService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msinventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ItemInventarioService {

    private final ItemInventarioRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio msinventario.
     * @return ResponseEntity con la lista de elementos
     */
    public List<ItemResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los items del inventario");
        List<ItemResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total items encontrados: {}", result.size());
        return result;
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public ItemResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo item por ID: {}", id);
        ItemResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id)));
        log.info("Item encontrado: {}", result.getIdItem());
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<ItemResponseDTO> stockBajo() {
        log.info("Obteniendo items con stock bajo");
        List<ItemResponseDTO> result = repo.findStockBajo().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Items con stock bajo: {}", result.size());
        return result;
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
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

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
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

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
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

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void eliminar(Long id) {
        log.info("Eliminando item inventario ID: {}", id);
        repo.findById(id).orElseThrow(() -> new ItemNotFoundException(id));
        repo.deleteById(id);
        log.info("Item inventario ID: {} eliminado correctamente", id);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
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
