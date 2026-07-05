package com.SistemaDeReserva.mspagos.service;
import com.SistemaDeReserva.mspagos.dto.*;
import com.SistemaDeReserva.mspagos.exception.PagoNotFoundException;
import com.SistemaDeReserva.mspagos.model.Pago;
import com.SistemaDeReserva.mspagos.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Negocio - PagoService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de mspagos.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PagoService {
    private final PagoRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio mspagos.
     * @return ResponseEntity con la lista de elementos
     */
    public List<PagoResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los pagos");
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public PagoResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo pago por ID: {}", id);
        return toDTO(repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id)));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<PagoResponseDTO> porReserva(Long idReserva) {
        log.info("Obteniendo pagos de la reserva ID: {}", idReserva);
        return repo.findByIdReserva(idReserva).stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    public PagoResponseDTO crear(PagoRequestDTO dto) {
        log.info("Creando pago: {}", dto);
        Pago p = Pago.builder()
                .idReserva(dto.getIdReserva())
                .monto(dto.getMonto())
                .metodoPago(dto.getMetodoPago())
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();
        PagoResponseDTO result = toDTO(repo.save(p));
        log.info("Pago creado con ID: {}", result.getIdPago());
        return result;
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public PagoResponseDTO confirmar(Long id) {
        log.info("Confirmando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if ("CONFIRMADO".equals(p.getEstado())) throw new IllegalStateException("El pago ya fue confirmado");
        if ("ANULADO".equals(p.getEstado())) throw new IllegalStateException("No se puede confirmar un pago anulado");
        p.setEstado("CONFIRMADO");
        p.setFechaPago(LocalDateTime.now());
        return toDTO(repo.save(p));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public PagoResponseDTO anular(Long id) {
        log.info("Anulando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if ("ANULADO".equals(p.getEstado())) throw new IllegalStateException("El pago ya fue anulado");
        if ("CONFIRMADO".equals(p.getEstado())) throw new IllegalStateException("No se puede anular un pago ya confirmado");
        p.setEstado("ANULADO");
        return toDTO(repo.save(p));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    public PagoResponseDTO actualizar(Long id, PagoRequestDTO dto) {
        log.info("Actualizando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if (!"PENDIENTE".equals(p.getEstado())) throw new IllegalStateException("Solo se pueden actualizar pagos en estado PENDIENTE");
        p.setMonto(dto.getMonto());
        p.setMetodoPago(dto.getMetodoPago());
        return toDTO(repo.save(p));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void eliminar(Long id) {
        log.info("Eliminando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if (!"PENDIENTE".equals(p.getEstado())) throw new IllegalStateException("Solo se pueden eliminar pagos en estado PENDIENTE");
        repo.deleteById(id);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    private PagoResponseDTO toDTO(Pago p) {
        return PagoResponseDTO.builder()
                .idPago(p.getIdPago())
                .idReserva(p.getIdReserva())
                .monto(p.getMonto())
                .metodoPago(p.getMetodoPago())
                .estado(p.getEstado())
                .fechaPago(p.getFechaPago())
                .build();
    }
}
