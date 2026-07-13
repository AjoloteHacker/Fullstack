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

    @Test
    public void testPorReserva() {
        Pago p = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .build();

        when(repo.findByIdReserva(10L)).thenReturn(List.of(p));

        List<PagoResponseDTO> res = service.porReserva(10L);
        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals(10L, res.get(0).getIdReserva());
    }

    @Test
    public void testConfirmarExitoso() {
        Pago p = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .estado("PENDIENTE")
                .build();

        Pago guardado = Pago.builder()
                .idPago(1L)
                .idReserva(10L)
                .estado("CONFIRMADO")
                .fechaPago(LocalDateTime.now())
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));
        when(repo.save(any(Pago.class))).thenReturn(guardado);

        PagoResponseDTO res = service.confirmar(1L);
        assertNotNull(res);
        assertEquals("CONFIRMADO", res.getEstado());
    }

    @Test
    public void testConfirmarYaConfirmado() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("CONFIRMADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.confirmar(1L);
        });
    }

    @Test
    public void testConfirmarAnulado() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("ANULADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.confirmar(1L);
        });
    }

    @Test
    public void testAnularExitoso() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("PENDIENTE")
                .build();

        Pago guardado = Pago.builder()
                .idPago(1L)
                .estado("ANULADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));
        when(repo.save(any(Pago.class))).thenReturn(guardado);

        PagoResponseDTO res = service.anular(1L);
        assertNotNull(res);
        assertEquals("ANULADO", res.getEstado());
    }

    @Test
    public void testAnularYaAnulado() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("ANULADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.anular(1L);
        });
    }

    @Test
    public void testAnularConfirmado() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("CONFIRMADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.anular(1L);
        });
    }

    @Test
    public void testActualizarExitoso() {
        PagoRequestDTO request = PagoRequestDTO.builder()
                .idReserva(10L)
                .monto(new BigDecimal("150.00"))
                .metodoPago("EFECTIVO")
                .build();

        Pago p = Pago.builder()
                .idPago(1L)
                .estado("PENDIENTE")
                .monto(new BigDecimal("100.00"))
                .build();

        Pago guardado = Pago.builder()
                .idPago(1L)
                .estado("PENDIENTE")
                .monto(new BigDecimal("150.00"))
                .metodoPago("EFECTIVO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));
        when(repo.save(any(Pago.class))).thenReturn(guardado);

        PagoResponseDTO res = service.actualizar(1L, request);
        assertNotNull(res);
        assertEquals(new BigDecimal("150.00"), res.getMonto());
    }

    @Test
    public void testActualizarNoPendiente() {
        PagoRequestDTO request = PagoRequestDTO.builder()
                .idReserva(10L)
                .monto(new BigDecimal("150.00"))
                .metodoPago("EFECTIVO")
                .build();

        Pago p = Pago.builder()
                .idPago(1L)
                .estado("CONFIRMADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.actualizar(1L, request);
        });
    }

    @Test
    public void testEliminarExitoso() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("PENDIENTE")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));
        doNothing().when(repo).deleteById(1L);

        assertDoesNotThrow(() -> {
            service.eliminar(1L);
        });
    }

    @Test
    public void testEliminarNoPendiente() {
        Pago p = Pago.builder()
                .idPago(1L)
                .estado("CONFIRMADO")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        assertThrows(IllegalStateException.class, () -> {
            service.eliminar(1L);
        });
    }
}
