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

@Slf4j
@Service
@RequiredArgsConstructor
public class PagoService {
    private final PagoRepository repo;

    public List<PagoResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los pagos");
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public PagoResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo pago por ID: {}", id);
        return toDTO(repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id)));
    }

    public List<PagoResponseDTO> porReserva(Long idReserva) {
        log.info("Obteniendo pagos de la reserva ID: {}", idReserva);
        return repo.findByIdReserva(idReserva).stream().map(this::toDTO).collect(Collectors.toList());
    }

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

    public PagoResponseDTO confirmar(Long id) {
        log.info("Confirmando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if ("CONFIRMADO".equals(p.getEstado())) throw new IllegalStateException("El pago ya fue confirmado");
        if ("ANULADO".equals(p.getEstado())) throw new IllegalStateException("No se puede confirmar un pago anulado");
        p.setEstado("CONFIRMADO");
        p.setFechaPago(LocalDateTime.now());
        return toDTO(repo.save(p));
    }

    public PagoResponseDTO anular(Long id) {
        log.info("Anulando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if ("ANULADO".equals(p.getEstado())) throw new IllegalStateException("El pago ya fue anulado");
        if ("CONFIRMADO".equals(p.getEstado())) throw new IllegalStateException("No se puede anular un pago ya confirmado");
        p.setEstado("ANULADO");
        return toDTO(repo.save(p));
    }

    public PagoResponseDTO actualizar(Long id, PagoRequestDTO dto) {
        log.info("Actualizando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if (!"PENDIENTE".equals(p.getEstado())) throw new IllegalStateException("Solo se pueden actualizar pagos en estado PENDIENTE");
        p.setMonto(dto.getMonto());
        p.setMetodoPago(dto.getMetodoPago());
        return toDTO(repo.save(p));
    }

    public void eliminar(Long id) {
        log.info("Eliminando pago ID: {}", id);
        Pago p = repo.findById(id).orElseThrow(() -> new PagoNotFoundException(id));
        if (!"PENDIENTE".equals(p.getEstado())) throw new IllegalStateException("Solo se pueden eliminar pagos en estado PENDIENTE");
        repo.deleteById(id);
    }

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
