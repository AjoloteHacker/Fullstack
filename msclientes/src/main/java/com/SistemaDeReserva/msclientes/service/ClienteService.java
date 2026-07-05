package com.SistemaDeReserva.msclientes.service;
import com.SistemaDeReserva.msclientes.dto.*;
import com.SistemaDeReserva.msclientes.exception.*;
import com.SistemaDeReserva.msclientes.model.Cliente;
import com.SistemaDeReserva.msclientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Negocio - ClienteService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msclientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio msclientes.
     * @return ResponseEntity con la lista de elementos
     */
    public List<ClienteResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los clientes activos");
        return repo.findByActivoTrue().stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public ClienteResponseDTO obtenerPorId(Long id) {
        log.info("Buscando cliente con ID: {}", id);
        return toDTO(repo.findById(id).orElseThrow(() -> new ClienteNotFoundException(id)));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    public ClienteResponseDTO crearCliente(ClienteRequestDTO dto) {
        log.info("Creando cliente con email: {}", dto.getEmail());
        if (repo.existsByEmail(dto.getEmail())) throw new EmailDuplicadoException(dto.getEmail());
        ClienteResponseDTO result = toDTO(repo.save(Cliente.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .activo(true).build()));
        log.info("Cliente creado con ID: {}", result.getIdCliente());
        return result;
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    public ClienteResponseDTO actualizarCliente(Long id, ClienteRequestDTO dto) {
        log.info("Actualizando cliente ID: {}", id);
        Cliente c = repo.findById(id).orElseThrow(() -> new ClienteNotFoundException(id));
        repo.findByEmail(dto.getEmail()).ifPresent(o -> {
            if (!o.getIdCliente().equals(id)) throw new EmailDuplicadoException(dto.getEmail());
        });
        c.setNombre(dto.getNombre());
        c.setApellido(dto.getApellido());
        c.setEmail(dto.getEmail());
        c.setTelefono(dto.getTelefono());
        return toDTO(repo.save(c));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void desactivarCliente(Long id) {
        log.info("Desactivando cliente ID: {}", id);
        Cliente c = repo.findById(id).orElseThrow(() -> new ClienteNotFoundException(id));
        c.setActivo(false);
        repo.save(c);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ClienteResponseDTO actualizarTelefono(Long id, String telefono) {
        log.info("Actualizando telefono cliente ID: {}", id);
        Cliente c = repo.findById(id).orElseThrow(() -> new ClienteNotFoundException(id));
        c.setTelefono(telefono);
        return toDTO(repo.save(c));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    private ClienteResponseDTO toDTO(Cliente c) {
        return ClienteResponseDTO.builder()
                .idCliente(c.getIdCliente())
                .nombre(c.getNombre())
                .apellido(c.getApellido())
                .email(c.getEmail())
                .telefono(c.getTelefono())
                .activo(c.getActivo())
                .build();
    }
}
