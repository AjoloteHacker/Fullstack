package com.SistemaDeReserva.msreservas.controller;

import com.SistemaDeReserva.msreservas.dto.ReservaRequestDTO;
import com.SistemaDeReserva.msreservas.dto.ReservaResponseDTO;
import com.SistemaDeReserva.msreservas.service.ReservaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReservaController.class)
public class ReservaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReservaService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testObtenerTodas() throws Exception {
        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .estado("PENDIENTE")
                .build();

        when(service.obtenerTodas()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/reservas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idReserva").value(1L))
                .andExpect(jsonPath("$[0].cantidadPersonas").value(4));
    }

    @Test
    public void testObtenerPorId() throws Exception {
        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/reservas/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idReserva").value(1L));
    }

    @Test
    public void testObtenerPorCliente() throws Exception {
        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .idCliente(100L)
                .build();

        when(service.porCliente(100L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/reservas/cliente/{idCliente}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idCliente").value(100L));
    }

    @Test
    public void testCrearReserva() throws Exception {
        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(5L)
                .fechaReserva(LocalDate.now().plusDays(1))
                .horaInicio(LocalTime.of(12, 0))
                .horaFin(LocalTime.of(14, 0))
                .cantidadPersonas(4)
                .build();

        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(5L)
                .estado("PENDIENTE")
                .build();

        when(service.crear(any(ReservaRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/reservas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idReserva").value(1L));
    }

    @Test
    public void testActualizarReserva() throws Exception {
        ReservaRequestDTO request = ReservaRequestDTO.builder()
                .idCliente(100L)
                .idMesa(10L)
                .fechaReserva(LocalDate.now().plusDays(2))
                .horaInicio(LocalTime.of(13, 0))
                .horaFin(LocalTime.of(15, 0))
                .cantidadPersonas(6)
                .build();

        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .idCliente(100L)
                .idMesa(10L)
                .build();

        when(service.actualizar(eq(1L), any(ReservaRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/reservas/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idMesa").value(10L));
    }

    @Test
    public void testCambiarEstado() throws Exception {
        ReservaResponseDTO response = ReservaResponseDTO.builder()
                .idReserva(1L)
                .estado("CONFIRMADA")
                .build();

        when(service.cambiarEstado(1L, "CONFIRMADA")).thenReturn(response);

        mockMvc.perform(patch("/api/v1/reservas/{id}/estado", 1L)
                        .param("estado", "CONFIRMADA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("CONFIRMADA"));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/reservas/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}
