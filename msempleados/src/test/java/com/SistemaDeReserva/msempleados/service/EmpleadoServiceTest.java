package com.SistemaDeReserva.msempleados.service;

import com.SistemaDeReserva.msempleados.dto.EmpleadoRequestDTO;
import com.SistemaDeReserva.msempleados.dto.EmpleadoResponseDTO;
import com.SistemaDeReserva.msempleados.exception.EmpleadoNotFoundException;
import com.SistemaDeReserva.msempleados.model.Empleado;
import com.SistemaDeReserva.msempleados.repository.EmpleadoRepository;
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
public class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository repo;

    @InjectMocks
    private EmpleadoService service;

    @Test
    public void testObtenerTodos() {
        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findByActivoTrue()).thenReturn(List.of(e));

        List<EmpleadoResponseDTO> res = service.obtenerTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Ana", res.get(0).getNombre());
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(e));

        EmpleadoResponseDTO res = service.obtenerPorId(1L);

        assertNotNull(res);
        assertEquals(1L, res.getIdEmpleado());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EmpleadoNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearEmpleadoExitoso() {
        EmpleadoRequestDTO request = EmpleadoRequestDTO.builder()
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .build();

        Empleado guardado = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findAll()).thenReturn(List.of());
        when(repo.save(any(Empleado.class))).thenReturn(guardado);

        EmpleadoResponseDTO res = service.crear(request);

        assertNotNull(res);
        assertEquals(1L, res.getIdEmpleado());
        assertEquals("ana@example.com", res.getEmail());
    }

    @Test
    public void testCrearEmpleadoEmailDuplicado() {
        EmpleadoRequestDTO request = EmpleadoRequestDTO.builder()
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .build();

        Empleado e = Empleado.builder()
                .idEmpleado(2L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findAll()).thenReturn(List.of(e));

        assertThrows(IllegalArgumentException.class, () -> {
            service.crear(request);
        });
    }

    @Test
    public void testPorCargo() {
        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .cargo("Mesera")
                .build();

        when(repo.findByCargo("Mesera")).thenReturn(List.of(e));

        List<EmpleadoResponseDTO> res = service.porCargo("Mesera");
        assertNotNull(res);
        assertEquals(1, res.size());
        assertEquals("Mesera", res.get(0).getCargo());
    }

    @Test
    public void testActualizarExitoso() {
        EmpleadoRequestDTO request = EmpleadoRequestDTO.builder()
                .nombre("Ana Modificada")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .build();

        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        Empleado guardado = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana Modificada")
                .apellido("Gomez")
                .cargo("Mesera")
                .email("ana@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(e));
        when(repo.save(any(Empleado.class))).thenReturn(guardado);

        EmpleadoResponseDTO res = service.actualizar(1L, request);
        assertNotNull(res);
        assertEquals("Ana Modificada", res.getNombre());
    }

    @Test
    public void testActualizarCargo() {
        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .cargo("Mesera")
                .build();

        Empleado guardado = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .cargo("Administradora")
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(e));
        when(repo.save(any(Empleado.class))).thenReturn(guardado);

        EmpleadoResponseDTO res = service.actualizarCargo(1L, "Administradora");
        assertNotNull(res);
        assertEquals("Administradora", res.getCargo());
    }

    @Test
    public void testDesactivar() {
        Empleado e = Empleado.builder()
                .idEmpleado(1L)
                .nombre("Ana")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(e));
        when(repo.save(any(Empleado.class))).thenReturn(e);

        assertDoesNotThrow(() -> {
            service.desactivar(1L);
        });

        assertFalse(e.getActivo());
    }
}
