package com.SistemaDeReserva.mspagos.service;

import com.SistemaDeReserva.mspagos.dto.PagoRequestDTO;
import com.SistemaDeReserva.mspagos.dto.PagoResponseDTO;
import com.SistemaDeReserva.mspagos.exception.PagoNotFoundException;
import com.SistemaDeReserva.mspagos.model.Pago;
import com.SistemaDeReserva.mspagos.repository.PagoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PagoServiceTest {

    @Mock
    private PagoRepository repo;

    @InjectMocks
    private PagoService service;

    @Test
    public void testObtenerTodos() {
        Pago p = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(repo.findAll()).thenReturn(List.of(p));

        List<PagoResponseDTO> res = service.obtenerTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("TARJETA", res.get(0).getMetodoPago());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Pago p = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        PagoResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdPago());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(PagoNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        PagoRequestDTO request = PagoRequestDTO.builder()
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .build();

        Pago guardado = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(repo.save(any(Pago.class))).thenReturn(guardado);

        PagoResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdPago());
        assertEquals("PENDIENTE", res.getEstado());
    }
}
