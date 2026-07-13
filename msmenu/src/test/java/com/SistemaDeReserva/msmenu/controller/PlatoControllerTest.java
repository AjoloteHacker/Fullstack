package com.SistemaDeReserva.msmenu.controller;

import com.SistemaDeReserva.msmenu.dto.PlatoRequestDTO;
import com.SistemaDeReserva.msmenu.dto.PlatoResponseDTO;
import com.SistemaDeReserva.msmenu.service.PlatoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PlatoController.class)
public class PlatoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PlatoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/menu"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPlato").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Pizza"));
    }

    @Test
    public void testDisponibles() throws Exception {
        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.disponibles()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/menu/disponibles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPlato").value(1))
                .andExpect(jsonPath("$[0].disponible").value(true));
    }

    @Test
    public void testPorCategoria() throws Exception {
        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.porCategoria("Italiana")).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/menu/categoria/Italiana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPlato").value(1))
                .andExpect(jsonPath("$[0].categoria").value("Italiana"));
    }

    @Test
    public void testPorId() throws Exception {
        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/menu/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPlato").value(1))
                .andExpect(jsonPath("$.nombre").value("Pizza"));
    }

    @Test
    public void testCrear() throws Exception {
        PlatoRequestDTO request = PlatoRequestDTO.builder()
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .build();

        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.crear(any(PlatoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/menu")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idPlato").value(1))
                .andExpect(jsonPath("$.nombre").value("Pizza"));
    }

    @Test
    public void testActualizar() throws Exception {
        PlatoRequestDTO request = PlatoRequestDTO.builder()
                .nombre("Pizza Modificada")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("12.50"))
                .categoria("Italiana")
                .build();

        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza Modificada")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("12.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(service.actualizar(eq(1L), any(PlatoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/menu/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Pizza Modificada"))
                .andExpect(jsonPath("$.precio").value(12.50));
    }

    @Test
    public void testDisponibilidad() throws Exception {
        PlatoResponseDTO response = PlatoResponseDTO.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(false)
                .build();

        when(service.cambiarDisponibilidad(1L, false)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/menu/1/disponibilidad")
                        .param("disponible", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.disponible").value(false));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/menu/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
