package com.SistemaDeReserva.msreportes.service;

import com.SistemaDeReserva.msreportes.dto.ReporteRequestDTO;
import com.SistemaDeReserva.msreportes.dto.ReporteResponseDTO;
import com.SistemaDeReserva.msreportes.exception.ReporteNotFoundException;
import com.SistemaDeReserva.msreportes.model.Reporte;
import com.SistemaDeReserva.msreportes.repository.ReporteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReporteServiceTest {

    @Mock
    private ReporteRepository repo;

    @InjectMocks
    private ReporteService service;

    @Test
    public void testObtenerTodos() {
        Reporte r = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(repo.findAll()).thenReturn(List.of(r));

        List<ReporteResponseDTO> res = service.obtenerTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("MENSUAL", res.get(0).getTipo());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Reporte r = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(r));

        ReporteResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdReporte());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ReporteNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearExitoso() {
        ReporteRequestDTO request = ReporteRequestDTO.builder()
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .build();

        Reporte guardado = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .fechaGeneracion(LocalDateTime.now())
                .build();

        when(repo.save(any(Reporte.class))).thenReturn(guardado);

        ReporteResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdReporte());
        assertEquals("MENSUAL", res.getTipo());
    }

    @Test
    public void testPorTipo() {
        Reporte r = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .build();

        when(repo.findByTipo("MENSUAL")).thenReturn(List.of(r));

        List<ReporteResponseDTO> res = service.porTipo("MENSUAL");
        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("MENSUAL", res.get(0).getTipo());
    }

    @Test
    public void testActualizarExitoso() {
        ReporteRequestDTO request = ReporteRequestDTO.builder()
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas Modificado")
                .datos("{total: 6000}")
                .build();

        Reporte existente = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas de Junio")
                .datos("{total: 5000}")
                .build();

        Reporte guardado = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .descripcion("Reporte de Ventas Modificado")
                .datos("{total: 6000}")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any(Reporte.class))).thenReturn(guardado);

        ReporteResponseDTO res = service.actualizar(1L, request);
        assertNotNull(res);
        assertEquals("Reporte de Ventas Modificado", res.getDescripcion());
        assertEquals("{total: 6000}", res.getDatos());
    }

    @Test
    public void testActualizarTipoExitoso() {
        Reporte existente = Reporte.builder()
                .idReporte(1L)
                .tipo("MENSUAL")
                .build();

        Reporte guardado = Reporte.builder()
                .idReporte(1L)
                .tipo("ANUAL")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any(Reporte.class))).thenReturn(guardado);

        ReporteResponseDTO res = service.actualizarTipo(1L, "ANUAL");
        assertNotNull(res);
        assertEquals("ANUAL", res.getTipo());
    }

    @Test
    public void testActualizarTipoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.actualizarTipo(1L, "");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.actualizarTipo(1L, null);
        });
    }

    @Test
    public void testEliminarExitoso() {
        Reporte existente = Reporte.builder()
                .idReporte(1L)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        doNothing().when(repo).deleteById(1L);

        assertDoesNotThrow(() -> {
            service.eliminar(1L);
        });

        verify(repo, times(1)).deleteById(1L);
    }
}
