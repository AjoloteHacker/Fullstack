package com.SistemaDeReserva.msempleados.service;
import com.SistemaDeReserva.msempleados.dto.*;
import com.SistemaDeReserva.msempleados.exception.EmpleadoNotFoundException;
import com.SistemaDeReserva.msempleados.model.Empleado;
import com.SistemaDeReserva.msempleados.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Negocio - EmpleadoService.java
 * 
 * Descripcion: Clase de servicio que encapsula la lógica de negocio para la gestión de msempleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository repo;

    /**
     * Obtiene todos los registros existentes en el microservicio msempleados.
     * @return ResponseEntity con la lista de elementos
     */
    public List<EmpleadoResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los empleados activos");
        return repo.findByActivoTrue().stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    public EmpleadoResponseDTO obtenerPorId(Long id) {
        log.info("Buscando empleado con ID: {}", id);
        return toDTO(repo.findById(id).orElseThrow(() -> new EmpleadoNotFoundException(id)));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public List<EmpleadoResponseDTO> porCargo(String cargo) {
        log.info("Buscando empleados por cargo: {}", cargo);
        return repo.findByCargo(cargo).stream().map(this::toDTO).collect(Collectors.toList());
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    public EmpleadoResponseDTO crear(EmpleadoRequestDTO dto) {
        log.info("Creando empleado con email: {}", dto.getEmail());
        boolean emailExiste = repo.findAll().stream()
                .anyMatch(e -> e.getEmail().equalsIgnoreCase(dto.getEmail()));
        if (emailExiste) throw new IllegalArgumentException("Ya existe un empleado con email: " + dto.getEmail());
        Empleado e = Empleado.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .cargo(dto.getCargo())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .activo(true)
                .build();
        EmpleadoResponseDTO result = toDTO(repo.save(e));
        log.info("Empleado creado con ID: {}", result.getIdEmpleado());
        return result;
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    public EmpleadoResponseDTO actualizar(Long id, EmpleadoRequestDTO dto) {
        log.info("Actualizando empleado ID: {}", id);
        Empleado e = repo.findById(id).orElseThrow(() -> new EmpleadoNotFoundException(id));
        e.setNombre(dto.getNombre());
        e.setApellido(dto.getApellido());
        e.setCargo(dto.getCargo());
        e.setEmail(dto.getEmail());
        e.setTelefono(dto.getTelefono());
        return toDTO(repo.save(e));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    public void desactivar(Long id) {
        log.info("Desactivando empleado ID: {}", id);
        Empleado e = repo.findById(id).orElseThrow(() -> new EmpleadoNotFoundException(id));
        e.setActivo(false);
        repo.save(e);
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public EmpleadoResponseDTO actualizarCargo(Long id, String cargo) {
        log.info("Actualizando cargo empleado ID: {}", id);
        Empleado e = repo.findById(id).orElseThrow(() -> new EmpleadoNotFoundException(id));
        e.setCargo(cargo);
        return toDTO(repo.save(e));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    private EmpleadoResponseDTO toDTO(Empleado e) {
        return EmpleadoResponseDTO.builder()
                .idEmpleado(e.getIdEmpleado())
                .nombre(e.getNombre())
                .apellido(e.getApellido())
                .cargo(e.getCargo())
                .email(e.getEmail())
                .telefono(e.getTelefono())
                .activo(e.getActivo())
                .build();
    }
}
