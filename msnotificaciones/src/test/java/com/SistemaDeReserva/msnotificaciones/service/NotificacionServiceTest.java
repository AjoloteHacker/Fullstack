package com.SistemaDeReserva.msnotificaciones.service;

import com.SistemaDeReserva.msnotificaciones.dto.NotificacionRequestDTO;
import com.SistemaDeReserva.msnotificaciones.dto.NotificacionResponseDTO;
import com.SistemaDeReserva.msnotificaciones.exception.NotificacionNotFoundException;
import com.SistemaDeReserva.msnotificaciones.model.Notificacion;
import com.SistemaDeReserva.msnotificaciones.repository.NotificacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificacionServiceTest {

    @Mock
    private NotificacionRepository repo;

    @InjectMocks
    private NotificacionService service;

    @Test
    public void testObtenerTodas() {
        Notificacion n = Notificacion.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(repo.findAll()).thenReturn(List.of(n));

        List<NotificacionResponseDTO> res = service.obtenerTodas();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("EMAIL", res.get(0).getTipo());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(NotificacionNotFoundException.class, () -> {
            service.marcarLeida(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        NotificacionRequestDTO request = NotificacionRequestDTO.builder()
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .build();

        Notificacion guardado = Notificacion.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(repo.save(any(Notificacion.class))).thenReturn(guardado);

        NotificacionResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdNotificacion());
        assertEquals("Tu reserva ha sido confirmada", res.getMensaje());
    }
}
