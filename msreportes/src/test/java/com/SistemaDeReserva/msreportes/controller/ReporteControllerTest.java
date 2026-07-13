package com.SistemaDeReserva.msreportes.controller;

import com.SistemaDeReserva.msreportes.dto.ReporteRequestDTO;
import com.SistemaDeReserva.msreportes.dto.ReporteResponseDTO;
import com.SistemaDeReserva.msreportes.service.ReporteService;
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

@WebMvcTest(ReporteController.class)
public class ReporteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReporteService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/reportes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idReporte").value(1))
                .andExpect(jsonPath("$[0].tipo").value("MENSUAL"));
    }

    @Test
    public void testPorId() throws Exception {
        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/reportes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idReporte").value(1))
                .andExpect(jsonPath("$.tipo").value("MENSUAL"));
    }

    @Test
    public void testPorTipo() throws Exception {
        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.porTipo("MENSUAL")).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/reportes/tipo/MENSUAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idReporte").value(1))
                .andExpect(jsonPath("$[0].tipo").value("MENSUAL"));
    }

    @Test
    public void testCrear() throws Exception {
        ReporteRequestDTO request = ReporteRequestDTO.builder()
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .build();

        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.crear(any(ReporteRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/reportes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idReporte").value(1))
                .andExpect(jsonPath("$.descripcion").value("Reporte de Ventas de Junio"));
    }

    @Test
    public void testActualizar() throws Exception {
        ReporteRequestDTO request = ReporteRequestDTO.builder()
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas Modificado")
                .datos("{total: 6000}")
                .build();

        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas Modificado")
                .datos("{total: 6000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.actualizar(eq(1L), any(ReporteRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/reportes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descripcion").value("Reporte de Ventas Modificado"));
    }

    @Test
    public void testActualizarTipo() throws Exception {
        ReporteResponseDTO response = ReporteResponseDTO.builder()
                .idReporte(1L)
                .tipo("ANUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(service.actualizarTipo(1L, "ANUAL")).thenReturn(response);

        mockMvc.perform(patch("/api/v1/reportes/1/tipo")
                        .param("tipo", "ANUAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipo").value("ANUAL"));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/reportes/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
