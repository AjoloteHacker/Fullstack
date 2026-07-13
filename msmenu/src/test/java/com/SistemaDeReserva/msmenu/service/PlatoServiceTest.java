package com.SistemaDeReserva.msmenu.service;

import com.SistemaDeReserva.msmenu.dto.PlatoRequestDTO;
import com.SistemaDeReserva.msmenu.dto.PlatoResponseDTO;
import com.SistemaDeReserva.msmenu.exception.PlatoNotFoundException;
import com.SistemaDeReserva.msmenu.model.Plato;
import com.SistemaDeReserva.msmenu.repository.PlatoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlatoServiceTest {

    @Mock
    private PlatoRepository repo;

    @InjectMocks
    private PlatoService service;

    @Test
    public void testObtenerTodos() {
        Plato p = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(repo.findAll()).thenReturn(List.of(p));

        List<PlatoResponseDTO> res = service.obtenerTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Pizza", res.get(0).getNombre());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Plato p = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(p));

        PlatoResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdPlato());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(PlatoNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        PlatoRequestDTO request = PlatoRequestDTO.builder()
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .build();

        Plato guardado = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(repo.save(any(Plato.class))).thenReturn(guardado);

        PlatoResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdPlato());
        assertEquals("Pizza", res.getNombre());
    }

    @Test
    public void testDisponibles() {
        Plato p = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .disponible(true)
                .build();

        when(repo.findByDisponibleTrue()).thenReturn(List.of(p));

        List<PlatoResponseDTO> res = service.disponibles();
        assertNotNull(res);
        assertEquals(1, res.size());
        assertTrue(res.get(0).getDisponible());
    }

    @Test
    public void testPorCategoria() {
        Plato p = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .categoria("Italiana")
                .build();

        when(repo.findByCategoria("Italiana")).thenReturn(List.of(p));

        List<PlatoResponseDTO> res = service.porCategoria("Italiana");
        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Italiana", res.get(0).getCategoria());
    }

    @Test
    public void testActualizarExitoso() {
        PlatoRequestDTO request = PlatoRequestDTO.builder()
                .nombre("Pizza Modificada")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("12.50"))
                .categoria("Italiana")
                .build();

        Plato existente = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("10.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        Plato guardado = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza Modificada")
                .descripcion("Pizza margarita")
                .precio(new BigDecimal("12.50"))
                .categoria("Italiana")
                .disponible(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any(Plato.class))).thenReturn(guardado);

        PlatoResponseDTO res = service.actualizar(1L, request);

        assertNotNull(res);
        assertEquals("Pizza Modificada", res.getNombre());
        assertEquals(new BigDecimal("12.50"), res.getPrecio());
    }

    @Test
    public void testCambiarDisponibilidadExitoso() {
        Plato existente = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .disponible(true)
                .build();

        Plato guardado = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .disponible(false)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any(Plato.class))).thenReturn(guardado);

        PlatoResponseDTO res = service.cambiarDisponibilidad(1L, false);

        assertNotNull(res);
        assertFalse(res.getDisponible());
    }

    @Test
    public void testEliminarExitoso() {
        Plato existente = Plato.builder()
                .idPlato(1L)
                .nombre("Pizza")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        doNothing().when(repo).deleteById(1L);

        assertDoesNotThrow(() -> {
            service.eliminar(1L);
        });

        verify(repo, times(1)).deleteById(1L);
    }
}
