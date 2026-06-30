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
}
