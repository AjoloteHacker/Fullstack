package com.SistemaDeReserva.msnotificaciones.controller;

import com.SistemaDeReserva.msnotificaciones.dto.NotificacionRequestDTO;
import com.SistemaDeReserva.msnotificaciones.dto.NotificacionResponseDTO;
import com.SistemaDeReserva.msnotificaciones.service.NotificacionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NotificacionController.class)
public class NotificacionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NotificacionService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodas() throws Exception {
        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(service.obtenerTodas()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/notificaciones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idNotificacion").value(1))
                .andExpect(jsonPath("$[0].tipo").value("EMAIL"));
    }

    @Test
    public void testPorCliente() throws Exception {
        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(service.porCliente(100L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/notificaciones/cliente/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idNotificacion").value(1))
                .andExpect(jsonPath("$[0].idCliente").value(100));
    }

    @Test
    public void testNoLeidas() throws Exception {
        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(service.noLeidas(100L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/notificaciones/cliente/100/no-leidas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idNotificacion").value(1))
                .andExpect(jsonPath("$[0].leida").value(false));
    }

    @Test
    public void testCrear() throws Exception {
        NotificacionRequestDTO request = NotificacionRequestDTO.builder()
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .build();

        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(service.crear(any(NotificacionRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/notificaciones")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idNotificacion").value(1))
                .andExpect(jsonPath("$.mensaje").value("Tu reserva ha sido confirmada"));
    }

    @Test
    public void testLeer() throws Exception {
        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("EMAIL")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(true)
                .build();

        when(service.marcarLeida(1L)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/notificaciones/1/leer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.leida").value(true));
    }

    @Test
    public void testActualizar() throws Exception {
        NotificacionRequestDTO request = NotificacionRequestDTO.builder()
                .idCliente(100L)
                .tipo("SMS")
                .mensaje("Tu reserva ha sido confirmada")
                .build();

        NotificacionResponseDTO response = NotificacionResponseDTO.builder()
                .idNotificacion(1L)
                .idCliente(100L)
                .tipo("SMS")
                .mensaje("Tu reserva ha sido confirmada")
                .fechaEnvio(LocalDateTime.now())
                .leida(false)
                .build();

        when(service.actualizar(eq(1L), any(NotificacionRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/notificaciones/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipo").value("SMS"));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/notificaciones/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
