package com.SistemaDeReserva.msclientes.controller;

import com.SistemaDeReserva.msclientes.dto.ClienteRequestDTO;
import com.SistemaDeReserva.msclientes.dto.ClienteResponseDTO;
import com.SistemaDeReserva.msclientes.service.ClienteService;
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

@WebMvcTest(ClienteController.class)
public class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClienteService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        ClienteResponseDTO response = ClienteResponseDTO.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idCliente").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Juan"));
    }

    @Test
    public void testPorId() throws Exception {
        ClienteResponseDTO response = ClienteResponseDTO.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/clientes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idCliente").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    public void testCrear() throws Exception {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .build();

        ClienteResponseDTO response = ClienteResponseDTO.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.crearCliente(any(ClienteRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idCliente").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    public void testActualizar() throws Exception {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan Modificado")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .build();

        ClienteResponseDTO response = ClienteResponseDTO.builder()
                .idCliente(1L)
                .nombre("Juan Modificado")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(service.actualizarCliente(eq(1L), any(ClienteRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/clientes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Juan Modificado"));
    }

    @Test
    public void testActualizarTelefono() throws Exception {
        ClienteResponseDTO response = ClienteResponseDTO.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56999999999")
                .activo(true)
                .build();

        when(service.actualizarTelefono(1L, "+56999999999")).thenReturn(response);

        mockMvc.perform(patch("/api/v1/clientes/1/telefono")
                        .param("telefono", "+56999999999"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.telefono").value("+56999999999"));
    }

    @Test
    public void testDesactivar() throws Exception {
        doNothing().when(service).desactivarCliente(1L);

        mockMvc.perform(delete("/api/v1/clientes/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).desactivarCliente(1L);
    }
}
