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

/**
 * Servicio de Negocio - ReporteService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msreportes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ReporteService {

    private final ReporteRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio msreportes.
     * @return ResponseEntity con la lista de elementos
     */
    public List<ReporteResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los reportes");
        List<ReporteResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reportes encontrados: {}", result.size());
        return result;
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public ReporteResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo reporte por ID: {}", id);
        ReporteResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id)));
        log.info("Reporte encontrado con ID: {}", id);
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<ReporteResponseDTO> porTipo(String tipo) {
        log.info("Obteniendo reportes por tipo: {}", tipo);
        List<ReporteResponseDTO> result = repo.findByTipo(tipo).stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reportes de tipo {}: {}", tipo, result.size());
        return result;
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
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

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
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

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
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

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void eliminar(Long id) {
        log.info("Eliminando reporte ID: {}", id);
        repo.findById(id).orElseThrow(() -> new ReporteNotFoundException(id));
        repo.deleteById(id);
        log.info("Reporte ID: {} eliminado correctamente", id);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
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
