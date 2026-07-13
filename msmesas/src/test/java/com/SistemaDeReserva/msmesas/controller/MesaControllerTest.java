package com.SistemaDeReserva.msmesas.controller;

import com.SistemaDeReserva.msmesas.dto.MesaRequestDTO;
import com.SistemaDeReserva.msmesas.dto.MesaResponseDTO;
import com.SistemaDeReserva.msmesas.service.MesaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MesaController.class)
public class MesaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MesaService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodas() throws Exception {
        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(service.obtenerTodas()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/mesas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idMesa").value(1))
                .andExpect(jsonPath("$[0].numero").value(5))
                .andExpect(jsonPath("$[0].ubicacion").value("Terraza"));
    }

    @Test
    public void testDisponibles() throws Exception {
        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(service.disponibles()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/mesas/disponibles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idMesa").value(1))
                .andExpect(jsonPath("$[0].disponible").value(true));
    }

    @Test
    public void testPorId() throws Exception {
        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/mesas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idMesa").value(1))
                .andExpect(jsonPath("$.numero").value(5));
    }

    @Test
    public void testCrear() throws Exception {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(service.crear(any(MesaRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/mesas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idMesa").value(1))
                .andExpect(jsonPath("$.numero").value(5));
    }

    @Test
    public void testActualizar() throws Exception {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(6)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(6)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(service.actualizar(eq(1L), any(MesaRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/mesas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numero").value(6));
    }

    @Test
    public void testDisponibilidad() throws Exception {
        MesaResponseDTO response = MesaResponseDTO.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(false)
                .build();

        when(service.cambiarDisponibilidad(1L, false)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/mesas/1/disponibilidad")
                        .param("disponible", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.disponible").value(false));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/mesas/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
