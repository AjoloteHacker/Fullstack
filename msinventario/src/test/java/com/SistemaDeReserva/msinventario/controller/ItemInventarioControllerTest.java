package com.SistemaDeReserva.msinventario.controller;

import com.SistemaDeReserva.msinventario.dto.ItemRequestDTO;
import com.SistemaDeReserva.msinventario.dto.ItemResponseDTO;
import com.SistemaDeReserva.msinventario.service.ItemInventarioService;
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

@WebMvcTest(ItemInventarioController.class)
public class ItemInventarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ItemInventarioService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testTodos() throws Exception {
        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(false)
                .build();

        when(service.obtenerTodos()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/inventario"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idItem").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Papas"));
    }

    @Test
    public void testPorId() throws Exception {
        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(false)
                .build();

        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/inventario/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idItem").value(1))
                .andExpect(jsonPath("$.nombre").value("Papas"));
    }

    @Test
    public void testStockBajo() throws Exception {
        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(5)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(true)
                .build();

        when(service.stockBajo()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/inventario/stock-bajo"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idItem").value(1))
                .andExpect(jsonPath("$[0].stockBajo").value(true));
    }

    @Test
    public void testCrear() throws Exception {
        ItemRequestDTO request = ItemRequestDTO.builder()
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(false)
                .build();

        when(service.crear(any(ItemRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/inventario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idItem").value(1))
                .andExpect(jsonPath("$.nombre").value("Papas"));
    }

    @Test
    public void testActualizar() throws Exception {
        ItemRequestDTO request = ItemRequestDTO.builder()
                .nombre("Papas Modificadas")
                .descripcion("Papas prefritas")
                .cantidad(60)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas Modificadas")
                .descripcion("Papas prefritas")
                .cantidad(60)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(false)
                .build();

        when(service.actualizar(eq(1L), any(ItemRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/inventario/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Papas Modificadas"))
                .andExpect(jsonPath("$.cantidad").value(60));
    }

    @Test
    public void testAjustar() throws Exception {
        ItemResponseDTO response = ItemResponseDTO.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(65)
                .unidad("kg")
                .stockMinimo(10)
                .stockBajo(false)
                .build();

        when(service.ajustarCantidad(1L, 15)).thenReturn(response);

        mockMvc.perform(patch("/api/v1/inventario/1/cantidad")
                        .param("cantidad", "15"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cantidad").value(65));
    }

    @Test
    public void testEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/inventario/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).eliminar(1L);
    }
}
