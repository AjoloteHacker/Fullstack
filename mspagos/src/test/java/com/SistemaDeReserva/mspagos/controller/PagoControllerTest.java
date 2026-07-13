package com.SistemaDeReserva.mspagos.controller;

import com.SistemaDeReserva.mspagos.dto.PagoRequestDTO;
import com.SistemaDeReserva.mspagos.dto.PagoResponseDTO;
import com.SistemaDeReserva.mspagos.service.PagoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PagoController.class)
public class PagoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PagoService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/pagos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPago").value(1))
                .andExpect(jsonPath("$[0].metodoPago").value("TARJETA"));
    }

    @Test
    public void testPorId() throws Exception {
        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/pagos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPago").value(1))
                .andExpect(jsonPath("$.idReserva").value(10));
    }

    @Test
    public void testPorReserva() throws Exception {
        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.porReserva(10L)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/pagos/reserva/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idPago").value(1))
                .andExpect(jsonPath("$[0].idReserva").value(10));
    }

    @Test
    public void testCrear() throws Exception {
        PagoRequestDTO request = PagoRequestDTO.builder()
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .build();

        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.crear(any(PagoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/pagos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idPago").value(1))
                .andExpect(jsonPath("$.estado").value("PENDIENTE"));
    }

    @Test
    public void testConfirmar() throws Exception {
        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("CONFIRMADO")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.confirmar(1L)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/pagos/1/confirmar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("CONFIRMADO"));
    }

    @Test
    public void testAnular() throws Exception {
        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("100.00"))
                .metodoPago("TARJETA")
                .estado("ANULADO")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.anular(1L)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/pagos/1/anular"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("ANULADO"));
    }

    @Test
    public void testActualizar() throws Exception {
        PagoRequestDTO request = PagoRequestDTO.builder()
                .idReserva(10L)
                .monto(new BigDecimal("150.00"))
                .metodoPago("EFECTIVO")
                .build();

        PagoResponseDTO response = PagoResponseDTO.builder()
                .idPago(1L)
                .idReserva(10L)
                .monto(new BigDecimal("150.00"))
                .metodoPago("EFECTIVO")
                .estado("PENDIENTE")
                .fechaPago(LocalDateTime.now())
                .build();

        when(service.actualizar(eq(1L), any(PagoRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/pagos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.monto").value(150.00))
                .andExpect(jsonPath("$.metodoPago").value("EFECTIVO"));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/pagos/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
