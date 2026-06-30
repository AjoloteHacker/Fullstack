package com.SistemaDeReserva.msmenu.service;
import com.SistemaDeReserva.msmenu.dto.*;
import com.SistemaDeReserva.msmenu.exception.PlatoNotFoundException;
import com.SistemaDeReserva.msmenu.model.Plato;
import com.SistemaDeReserva.msmenu.repository.PlatoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PlatoService {

    private final PlatoRepository repo;

    public List<PlatoResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los platos");
        List<PlatoResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total platos encontrados: {}", result.size());
        return result;
    }

    public List<PlatoResponseDTO> disponibles() {
        log.info("Obteniendo platos disponibles");
        List<PlatoResponseDTO> result = repo.findByDisponibleTrue().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total platos disponibles: {}", result.size());
        return result;
    }

    public List<PlatoResponseDTO> porCategoria(String cat) {
        log.info("Obteniendo platos por categoria: {}", cat);
        List<PlatoResponseDTO> result = repo.findByCategoria(cat).stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Platos encontrados en categoria {}: {}", cat, result.size());
        return result;
    }

    public PlatoResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo plato por ID: {}", id);
        PlatoResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new PlatoNotFoundException(id)));
        log.info("Plato encontrado: {}", result.getIdPlato());
        return result;
    }

    public PlatoResponseDTO crear(PlatoRequestDTO dto) {
        log.info("Creando plato: {}", dto.getNombre());
        Plato p = Plato.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .categoria(dto.getCategoria())
                .disponible(true)
                .build();
        PlatoResponseDTO result = toDTO(repo.save(p));
        log.info("Plato creado con ID: {}", result.getIdPlato());
        return result;
    }

    public PlatoResponseDTO actualizar(Long id, PlatoRequestDTO dto) {
        log.info("Actualizando plato ID: {}", id);
        Plato p = repo.findById(id).orElseThrow(() -> new PlatoNotFoundException(id));
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setCategoria(dto.getCategoria());
        PlatoResponseDTO result = toDTO(repo.save(p));
        log.info("Plato actualizado con ID: {}", result.getIdPlato());
        return result;
    }

    public PlatoResponseDTO cambiarDisponibilidad(Long id, Boolean disponible) {
        log.info("Cambiando disponibilidad de plato ID: {} a {}", id, disponible);
        Plato p = repo.findById(id).orElseThrow(() -> new PlatoNotFoundException(id));
        p.setDisponible(disponible);
        PlatoResponseDTO result = toDTO(repo.save(p));
        log.info("Disponibilidad de plato ID: {} actualizada a {}", id, disponible);
        return result;
    }

    public void eliminar(Long id) {
        log.info("Eliminando plato ID: {}", id);
        repo.findById(id).orElseThrow(() -> new PlatoNotFoundException(id));
        repo.deleteById(id);
        log.info("Plato ID: {} eliminado correctamente", id);
    }

    private PlatoResponseDTO toDTO(Plato p) {
        return PlatoResponseDTO.builder()
                .idPlato(p.getIdPlato())
                .nombre(p.getNombre())
                .descripcion(p.getDescripcion())
                .precio(p.getPrecio())
                .categoria(p.getCategoria())
                .disponible(p.getDisponible())
                .build();
    }
}
