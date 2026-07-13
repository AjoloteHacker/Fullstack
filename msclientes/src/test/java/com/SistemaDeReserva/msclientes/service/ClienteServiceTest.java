package com.SistemaDeReserva.msclientes.service;

import com.SistemaDeReserva.msclientes.dto.ClienteRequestDTO;
import com.SistemaDeReserva.msclientes.dto.ClienteResponseDTO;
import com.SistemaDeReserva.msclientes.exception.ClienteNotFoundException;
import com.SistemaDeReserva.msclientes.exception.EmailDuplicadoException;
import com.SistemaDeReserva.msclientes.model.Cliente;
import com.SistemaDeReserva.msclientes.repository.ClienteRepository;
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
public class ClienteServiceTest {

    @Mock
    private ClienteRepository repo;

    @InjectMocks
    private ClienteService service;

    @Test
    public void testObtenerTodos() {
        Cliente cliente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findByActivoTrue()).thenReturn(List.of(cliente));

        List<ClienteResponseDTO> resultado = service.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
        verify(repo, times(1)).findByActivoTrue();
    }

    @Test
    public void testObtenerPorIdExitoso() {
        Cliente cliente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(cliente));

        ClienteResponseDTO resultado = service.obtenerPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getIdCliente());
        assertEquals("Juan", resultado.getNombre());
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClienteNotFoundException.class, () -> {
            service.obtenerPorId(1L);
        });
    }

    @Test
    public void testCrearClienteExitoso() {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .build();

        Cliente guardado = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.existsByEmail(request.getEmail())).thenReturn(false);
        when(repo.save(any(Cliente.class))).thenReturn(guardado);

        ClienteResponseDTO resultado = service.crearCliente(request);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getIdCliente());
        assertEquals("juan.perez@example.com", resultado.getEmail());
    }

    @Test
    public void testCrearClienteEmailDuplicado() {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .build();

        when(repo.existsByEmail(request.getEmail())).thenReturn(true);

        assertThrows(EmailDuplicadoException.class, () -> {
            service.crearCliente(request);
        });
    }

    @Test
    public void testActualizarClienteExitoso() {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan Modificado")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .build();

        Cliente existente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        Cliente guardado = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan Modificado")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.findByEmail(request.getEmail())).thenReturn(Optional.of(existente));
        when(repo.save(any(Cliente.class))).thenReturn(guardado);

        ClienteResponseDTO resultado = service.actualizarCliente(1L, request);

        assertNotNull(resultado);
        assertEquals("Juan Modificado", resultado.getNombre());
    }

    @Test
    public void testActualizarClienteEmailDuplicado() {
        ClienteRequestDTO request = ClienteRequestDTO.builder()
                .nombre("Juan")
                .apellido("Perez")
                .email("duplicado@example.com")
                .telefono("+56912345678")
                .build();

        Cliente existente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        Cliente otroCliente = Cliente.builder()
                .idCliente(2L)
                .nombre("Pedro")
                .apellido("Gomez")
                .email("duplicado@example.com")
                .telefono("+56987654321")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.findByEmail(request.getEmail())).thenReturn(Optional.of(otroCliente));

        assertThrows(EmailDuplicadoException.class, () -> {
            service.actualizarCliente(1L, request);
        });
    }

    @Test
    public void testActualizarClienteNoEncontrado() {
        ClienteRequestDTO request = ClienteRequestDTO.builder().build();
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClienteNotFoundException.class, () -> {
            service.actualizarCliente(1L, request);
        });
    }

    @Test
    public void testDesactivarClienteExitoso() {
        Cliente existente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));

        service.desactivarCliente(1L);

        assertFalse(existente.getActivo());
        verify(repo, times(1)).save(existente);
    }

    @Test
    public void testDesactivarClienteNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClienteNotFoundException.class, () -> {
            service.desactivarCliente(1L);
        });
    }

    @Test
    public void testActualizarTelefonoExitoso() {
        Cliente existente = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56912345678")
                .activo(true)
                .build();

        Cliente guardado = Cliente.builder()
                .idCliente(1L)
                .nombre("Juan")
                .apellido("Perez")
                .email("juan.perez@example.com")
                .telefono("+56999999999")
                .activo(true)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(existente));
        when(repo.save(any(Cliente.class))).thenReturn(guardado);

        ClienteResponseDTO resultado = service.actualizarTelefono(1L, "+56999999999");

        assertNotNull(resultado);
        assertEquals("+56999999999", resultado.getTelefono());
    }

    @Test
    public void testActualizarTelefonoNoEncontrado() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClienteNotFoundException.class, () -> {
            service.actualizarTelefono(1L, "+56999999999");
        });
    }
}
