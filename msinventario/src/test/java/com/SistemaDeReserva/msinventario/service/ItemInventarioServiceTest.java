package com.SistemaDeReserva.msinventario.service;

import com.SistemaDeReserva.msinventario.dto.ItemRequestDTO;
import com.SistemaDeReserva.msinventario.dto.ItemResponseDTO;
import com.SistemaDeReserva.msinventario.exception.ItemNotFoundException;
import com.SistemaDeReserva.msinventario.model.ItemInventario;
import com.SistemaDeReserva.msinventario.repository.ItemInventarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ItemInventarioServiceTest {

    @Mock
    private ItemInventarioRepository repo;

    @InjectMocks
    private ItemInventarioService service;

    @Test
    public void testObtenerTodos() {
        ItemInventario item = ItemInventario.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        when(repo.findAll()).thenReturn(List.of(item));

        List<ItemResponseDTO> res = service.obtenerTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Papas", res.get(0).getNombre());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        ItemInventario item = ItemInventario.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(item));

        ItemResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdItem());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ItemNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        ItemRequestDTO request = ItemRequestDTO.builder()
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        ItemInventario guardado = ItemInventario.builder()
                .idItem(1L)
                .nombre("Papas")
                .descripcion("Papas prefritas")
                .cantidad(50)
                .unidad("kg")
                .stockMinimo(10)
                .build();

        when(repo.save(any(ItemInventario.class))).thenReturn(guardado);

        ItemResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdItem());
        assertEquals("Papas", res.getNombre());
    }
}
