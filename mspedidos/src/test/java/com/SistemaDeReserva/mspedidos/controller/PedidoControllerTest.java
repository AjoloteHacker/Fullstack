package com.SistemaDeReserva.mspedidos.controller;

import com.SistemaDeReserva.mspedidos.dto.PedidoRequestDTO;
import com.SistemaDeReserva.mspedidos.dto.PedidoResponseDTO;
import com.SistemaDeReserva.mspedidos.service.PedidoService;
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

@WebMvcTest(PedidoController.class)
public class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("30.00"))
                .estado("PENDIENTE")
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/pedidos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPedido").value(1))
                .andExpect(jsonPath("$[0].estado").value("PENDIENTE"));
    }

    @Test
    public void testPorId() throws Exception {
        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("30.00"))
                .estado("PENDIENTE")
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/pedidos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPedido").value(1))
                .andExpect(jsonPath("$.idReserva").value(10));
    }

    @Test
    public void testPorReserva() throws Exception {
        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("30.00"))
                .estado("PENDIENTE")
                .build();

        when(service.porReserva(10L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/pedidos/reserva/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPedido").value(1))
                .andExpect(jsonPath("$[0].idReserva").value(10));
    }

    @Test
    public void testCrear() throws Exception {
        PedidoRequestDTO request = PedidoRequestDTO.builder()
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .build();

        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("30.00"))
                .estado("PENDIENTE")
                .build();

        when(service.crear(any(PedidoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idPedido").value(1))
                .andExpect(jsonPath("$.estado").value("PENDIENTE"));
    }

    @Test
    public void testActualizar() throws Exception {
        PedidoRequestDTO request = PedidoRequestDTO.builder()
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(3)
                .precioUnitario(new BigDecimal("15.00"))
                .build();

        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(3)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("45.00"))
                .estado("PENDIENTE")
                .build();

        when(service.actualizar(eq(1L), any(PedidoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/pedidos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cantidad").value(3))
                .andExpect(jsonPath("$.total").value(45.00));
    }

    @Test
    public void testEstado() throws Exception {
        PedidoResponseDTO response = PedidoResponseDTO.builder()
                .idPedido(1L)
                .idReserva(10L)
                .idPlato(20L)
                .cantidad(2)
                .precioUnitario(new BigDecimal("15.00"))
                .total(new BigDecimal("30.00"))
                .estado("LISTO")
                .build();

        when(service.cambiarEstado(1L, "LISTO")).thenReturn(response);

        mockMvc.perform(patch("/api/v1/pedidos/1/estado")
                        .param("estado", "LISTO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("LISTO"));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/pedidos/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
