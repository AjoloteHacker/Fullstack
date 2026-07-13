package com.SistemaDeReserva.msempleados.controller;

import com.SistemaDeReserva.msempleados.dto.EmpleadoRequestDTO;
import com.SistemaDeReserva.msempleados.dto.EmpleadoResponseDTO;
import com.SistemaDeReserva.msempleados.service.EmpleadoService;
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

@WebMvcTest(EmpleadoController.class)
public class EmpleadoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmpleadoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/empleados"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idEmpleado").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Ana"));
    }

    @Test
    public void testPorId() throws Exception {
        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/empleados/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idEmpleado").value(1))
                .andExpect(jsonPath("$.nombre").value("Ana"));
    }

    @Test
    public void testPorCargo() throws Exception {
        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.porCargo("Mesera")).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/empleados/cargo/Mesera"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idEmpleado").value(1))
                .andExpect(jsonPath("$[0].cargo").value("Mesera"));
    }

    @Test
    public void testCrear() throws Exception {
        EmpleadoRequestDTO request = EmpleadoRequestDTO.builder()
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .build();

        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.crear(any(EmpleadoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/empleados")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idEmpleado").value(1))
                .andExpect(jsonPath("$.email").value("ana@example.com"));
    }

    @Test
    public void testActualizar() throws Exception {
        EmpleadoRequestDTO request = EmpleadoRequestDTO.builder()
                .nombre("Ana Modificada")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .build();

        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana Modificada")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.actualizar(eq(1L), any(EmpleadoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/empleados/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Ana Modificada"));
    }

    @Test
    public void testActualizarCargo() throws Exception {
        EmpleadoResponseDTO response = EmpleadoResponseDTO.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Administradora")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.actualizarCargo(1L, "Administradora")).thenReturn(response);

        mockMvc.perform(patch("/api/v1/empleados/1/cargo")
                        .param("cargo", "Administradora"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cargo").value("Administradora"));
    }

    @Test
    public void testDesactivar() throws Exception {
        doNothing().when(service).desactivar(1L);

        mockMvc.perform(delete("/api/v1/empleados/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).desactivar(1L);
    }
}
