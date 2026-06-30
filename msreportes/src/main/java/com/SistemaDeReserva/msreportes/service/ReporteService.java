package com.SistemaDeReserva.msreportes.service;
import com.SistemaDeReserva.msreportes.dto.*;
import com.SistemaDeReserva.msreportes.exception.ReporteNotFoundException;
import com.SistemaDeReserva.msreportes.model.Reporte;
import com.SistemaDeReserva.msreportes.repository.ReporteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReporteService {

    private final ReporteRepository repo;

    public List<ReporteResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los reportes");
        List<ReporteResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reportes encontrados: {}", result.size());
        return result;
    }

    public ReporteResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo reporte por ID: {}", id);
        ReporteResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id)));
        log.info("Reporte encontrado con ID: {}", id);
        return result;
    }

    public List<ReporteResponseDTO> porTipo(String tipo) {
        log.info("Obteniendo reportes por tipo: {}", tipo);
        List<ReporteResponseDTO> result = repo.findByTipo(tipo).stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reportes de tipo {}: {}", tipo, result.size());
        return result;
    }

    public ReporteResponseDTO crear(ReporteRequestDTO dto) {
        log.info("Creando reporte: {}", dto);
        Reporte r = Reporte.builder()
                .tipo(dto.getTipo())
                .descripcion(dto.getDescripcion())
                .datos(dto.getDatos())
                .fechaGeneracion(LocalDateTime.now())
                .build();
        ReporteResponseDTO result = toDTO(repo.save(r));
        log.info("Reporte creado con ID: {}", result.getIdReporte());
        return result;
    }

    public ReporteResponseDTO actualizar(Long id, ReporteRequestDTO dto) {
        log.info("Actualizando reporte ID: {}", id);
        Reporte r = repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id));
        r.setTipo(dto.getTipo());
        r.setDescripcion(dto.getDescripcion());
        r.setDatos(dto.getDatos());
        ReporteResponseDTO result = toDTO(repo.save(r));
        log.info("Reporte ID: {} actualizado correctamente", id);
        return result;
    }

    public ReporteResponseDTO actualizarTipo(Long id, String tipo) {
        log.info("Actualizando tipo reporte ID: {} a {}", id, tipo);
        if (tipo == null || tipo.isBlank())
            throw new IllegalArgumentException("El tipo de reporte no puede estar vacío");
        Reporte r = repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id));
        r.setTipo(tipo);
        ReporteResponseDTO result = toDTO(repo.save(r));
        log.info("Tipo del reporte ID: {} actualizado a {}", id, tipo);
        return result;
    }

    public void eliminar(Long id) {
        log.info("Eliminando reporte ID: {}", id);
        repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id));
        repo.deleteById(id);
        log.info("Reporte ID: {} eliminado correctamente", id);
    }

    private ReporteResponseDTO toDTO(Reporte r) {
        return ReporteResponseDTO.builder()
                .idReporte(r.getIdReporte())
                .tipo(r.getTipo())
                .descripcion(r.getDescripcion())
                .datos(r.getDatos())
                .fechaGeneracion(r.getFechaGeneracion())
                .build();
    }
}
