package com.SistemaDeReserva.msmesas.service;

import com.SistemaDeReserva.msmesas.dto.MesaRequestDTO;
import com.SistemaDeReserva.msmesas.dto.MesaResponseDTO;
import com.SistemaDeReserva.msmesas.exception.MesaNotFoundException;
import com.SistemaDeReserva.msmesas.model.Mesa;
import com.SistemaDeReserva.msmesas.repository.MesaRepository;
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
public class MesaServiceTest {

    @Mock
    private MesaRepository repo;

    @InjectMocks
    private MesaService service;

    @Test
    public void testObtenerTodas() {
        Mesa m = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(repo.findAll()).thenReturn(List.of(m));

        List<MesaResponseDTO> res = service.obtenerTodas();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals(5, res.get(0).getNumero());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Mesa m = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(m));

        MesaResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdMesa());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(MesaNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        Mesa guardado = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(repo.findAll()).thenReturn(List.of());
        when(repo.save(any(Mesa.class))).thenReturn(guardado);

        MesaResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdMesa());
        assertEquals(5, res.getNumero());
    }

    @Test
    public void testCrearDuplicado() {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        Mesa existente = Mesa.builder()
                .idMesa(2L)
                .numero(5)
                .build();

        when(repo.findAll()).thenReturn(List.of(existente));

        assertThrows(IllegalArgumentException.class, () -> {
            service.crear(request);
        });
    }

    @Test
    public void testActualizarExitoso() {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(6)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        Mesa existente = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        Mesa guardado = Mesa.builder()
                .idMesa(1L)
                .numero(6)
                .capacidad(4)
                .ubicacion("Terraza")
                .disponible(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.findAll()).thenReturn(List.of(existente));
        when(repo.save(any(Mesa.class))).thenReturn(guardado);

        MesaResponseDTO res = service.actualizar(1L, request);

        assertNotNull(res);
        assertEquals(6, res.getNumero());
    }

    @Test
    public void testActualizarDuplicado() {
        MesaRequestDTO request = MesaRequestDTO.builder()
                .numero(6)
                .capacidad(4)
                .ubicacion("Terraza")
                .build();

        Mesa existente = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .build();

        Mesa otraMesa = Mesa.builder()
                .idMesa(2L)
                .numero(6)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.findAll()).thenReturn(List.of(existente, otraMesa));

        assertThrows(IllegalArgumentException.class, () -> {
            service.actualizar(1L, request);
        });
    }

    @Test
    public void testDisponibles() {
        Mesa m = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .disponible(true)
                .build();

        when(repo.findByDisponibleTrue()).thenReturn(List.of(m));

        List<MesaResponseDTO> res = service.disponibles();
        assertNotNull(res);
        assertEquals(1, res.size());
    }

    @Test
    public void testCambiarDisponibilidadExitoso() {
        Mesa m = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .disponible(true)
                .build();

        Mesa guardada = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .disponible(false)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(m));
        when(repo.save(any(Mesa.class))).thenReturn(guardada);

        MesaResponseDTO res = service.cambiarDisponibilidad(1L, false);
        assertNotNull(res);
        assertFalse(res.getDisponible());
    }

    @Test
    public void testEliminarExitoso() {
        Mesa m = Mesa.builder()
                .idMesa(1L)
                .numero(5)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(m));
        doNothing().when(repo).deleteById(1L);

        assertDoesNotThrow(() -> {
            service.eliminar(1L);
        });

        verify(repo, times(1)).deleteById(1L);
    }
}
