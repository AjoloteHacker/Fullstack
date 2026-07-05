package com.SistemaDeReserva.msreservas.service;
import com.SistemaDeReserva.msreservas.dto.*;
import com.SistemaDeReserva.msreservas.exception.ReservaNotFoundException;
import com.SistemaDeReserva.msreservas.model.Reserva;
import com.SistemaDeReserva.msreservas.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Servicio de Negocio - ReservaService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msreservas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository repo;

    private static final Set<String> ESTADOS_RESERVA = Set.of(
            "PENDIENTE", "CONFIRMADA", "CANCELADA", "COMPLETADA");

    /**
     * Obtiene todos los registros existentes en el microservicio msreservas.
     * @return ResponseEntity con la lista de elementos
     */
    public List<ReservaResponseDTO> obtenerTodas() {
        log.info("Obteniendo todas las reservas");
        List<ReservaResponseDTO> result = repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reservas encontradas: {}", result.size());
        return result;
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public ReservaResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo reserva por ID: {}", id);
        ReservaResponseDTO result = toDTO(repo.findById(id).orElseThrow(() -> new ReservaNotFoundException(id)));
        log.info("Reserva encontrada con ID: {}", id);
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<ReservaResponseDTO> porCliente(Long idCliente) {
        log.info("Obteniendo reservas por cliente ID: {}", idCliente);
        List<ReservaResponseDTO> result = repo.findByIdCliente(idCliente).stream().map(this::toDTO).collect(Collectors.toList());
        log.info("Total reservas para cliente {}: {}", idCliente, result.size());
        return result;
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    public ReservaResponseDTO crear(ReservaRequestDTO dto) {
        log.info("Creando reserva para cliente ID: {} en mesa ID: {}", dto.getIdCliente(), dto.getIdMesa());
        if (dto.getFechaReserva() != null && dto.getFechaReserva().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de reserva no puede ser en el pasado");
        if (dto.getCantidadPersonas() != null && dto.getCantidadPersonas() <= 0)
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a 0");
        Reserva r = Reserva.builder()
                .idCliente(dto.getIdCliente())
                .idMesa(dto.getIdMesa())
                .fechaReserva(dto.getFechaReserva())
                .horaInicio(dto.getHoraInicio())
                .horaFin(dto.getHoraFin())
                .cantidadPersonas(dto.getCantidadPersonas())
                .observaciones(dto.getObservaciones())
                .estado("PENDIENTE")
                .build();
        ReservaResponseDTO result = toDTO(repo.save(r));
        log.info("Reserva creada con ID: {}", result.getIdReserva());
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ReservaResponseDTO cambiarEstado(Long id, String estado) {
        log.info("Cambiando estado reserva ID: {} a {}", id, estado);
        if (!ESTADOS_RESERVA.contains(estado))
            throw new IllegalArgumentException("Estado invalido: " + estado + ". Valores permitidos: " + ESTADOS_RESERVA);
        Reserva r = repo.findById(id).orElseThrow(() -> new ReservaNotFoundException(id));
        r.setEstado(estado);
        ReservaResponseDTO result = toDTO(repo.save(r));
        log.info("Estado de reserva ID: {} cambiado a {}", id, estado);
        return result;
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    public ReservaResponseDTO actualizar(Long id, ReservaRequestDTO dto) {
        log.info("Actualizando reserva ID: {}", id);
        Reserva r = repo.findById(id).orElseThrow(() -> new ReservaNotFoundException(id));
        if ("CANCELADA".equals(r.getEstado()) || "COMPLETADA".equals(r.getEstado()))
            throw new IllegalStateException("No se puede modificar una reserva en estado: " + r.getEstado());
        r.setIdMesa(dto.getIdMesa());
        r.setFechaReserva(dto.getFechaReserva());
        r.setHoraInicio(dto.getHoraInicio());
        r.setHoraFin(dto.getHoraFin());
        r.setCantidadPersonas(dto.getCantidadPersonas());
        r.setObservaciones(dto.getObservaciones());
        ReservaResponseDTO result = toDTO(repo.save(r));
        log.info("Reserva ID: {} actualizada correctamente", id);
        return result;
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void eliminar(Long id) {
        log.info("Eliminando reserva ID: {}", id);
        repo.findById(id).orElseThrow(() -> new ReservaNotFoundException(id));
        repo.deleteById(id);
        log.info("Reserva ID: {} eliminada correctamente", id);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    private ReservaResponseDTO toDTO(Reserva r) {
        return ReservaResponseDTO.builder()
                .idReserva(r.getIdReserva())
                .idCliente(r.getIdCliente())
                .idMesa(r.getIdMesa())
                .fechaReserva(r.getFechaReserva())
                .horaInicio(r.getHoraInicio())
                .horaFin(r.getHoraFin())
                .cantidadPersonas(r.getCantidadPersonas())
                .estado(r.getEstado())
                .observaciones(r.getObservaciones())
                .build();
    }
}
