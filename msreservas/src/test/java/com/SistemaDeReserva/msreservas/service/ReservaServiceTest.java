package com.SistemaDeReserva.msreservas.service;

import com.SistemaDeReserva.msreservas.dto.ReservaRequestDTO;
import com.SistemaDeReserva.msreservas.dto.ReservaResponseDTO;
import com.SistemaDeReserva.msreservas.exception.ReservaNotFoundException;
import com.SistemaDeReserva.msreservas.model.Reserva;
import com.SistemaDeReserva.msreservas.repository.ReservaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository repo;

    @InjectMocks
    private ReservaService service;

    @Test
    public void testObtenerTodas() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(repo.findAll()).thenReturn(List.of(r));

        List<ReservaResponseDTO> res = service.obtenerTodas();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals(4, res.get(0).getCantidadPersonas());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));

        ReservaResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdReserva());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ReservaNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testPorCliente() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(repo.findByIdCliente(100L)).thenReturn(List.of(r));

        List<ReservaResponseDTO> res = service.porCliente(100L);

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals(100L, res.get(0).getIdCliente());
    }

    @Test
    public void testCrearExitoso() {
        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .build();

        Reserva guardado = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(repo.save(any(Reserva.class))).thenReturn(guardado);

        ReservaResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdReserva());
        assertEquals("PENDIENTE", res.getEstado());
    }

    @Test
    public void testCrearFechaPasada() {
        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().minusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .build();

        assertThrows(IllegalArgumentException.class, () -> {
            service.crear(request);
        });
    }

    @Test
    public void testCrearCantidadPersonasInvalida() {
        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(0)
                .build();

        assertThrows(IllegalArgumentException.class, () -> {
            service.crear(request);
        });
    }

    @Test
    public void testCambiarEstadoExitoso() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));
        when(repo.save(any(Reserva.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ReservaResponseDTO res = service.cambiarEstado(1L, "CONFIRMADA");

        assertNotNull(res);
        assertEquals("CONFIRMADA", res.getEstado());
    }

    @Test
    public void testCambiarEstadoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.cambiarEstado(1L, "INVALIDO");
        });
    }

    @Test
    public void testActualizarExitoso() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(10L)
                .fechaReserva(LocalDate.now().plusDays(2))
                .horaInicio(LocalTime.of(13, 0))
                .horaFin(LocalTime.of(15, 0))
                .cantidadPersonas(6)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));
        when(repo.save(any(Reserva.class))).thenAnswer(invocation -> invocation.getArgument(0));

        ReservaResponseDTO res = service.actualizar(1L, request);

        assertNotNull(res);
        assertEquals(10L, res.getIdMesa());
        assertEquals(6, res.getCantidadPersonas());
    }

    @Test
    public void testActualizarReservaCancelada() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("CANCELADA")
                .build();

        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(10L)
                .fechaReserva(LocalDate.now().plusDays(2))
                .horaInicio(LocalTime.of(13, 0))
                .horaFin(LocalTime.of(15, 0))
                .cantidadPersonas(6)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));

        assertThrows(IllegalStateException.class, () -> {
            service.actualizar(1L, request);
        });
    }

    @Test
    public void testEliminarExitoso() {
        Reserva r = Reserva.builder()
                .idReserva(1L)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));
        doNothing().when(repo).deleteById(1L);

        assertDoesNotThrow(() -> {
            service.eliminar(1L);
        });

        verify(repo, times(1)).deleteById(1L);
    }
}
