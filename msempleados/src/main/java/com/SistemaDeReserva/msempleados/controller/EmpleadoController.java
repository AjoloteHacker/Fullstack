package com.SistemaDeReserva.msempleados.controller;
import com.SistemaDeReserva.msempleados.dto.*;
import com.SistemaDeReserva.msempleados.service.EmpleadoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - EmpleadoController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msempleados. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msempleados.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> todos() {
        log.info("GET /api/v1/empleados");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/empleados/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/cargo/{cargo}")
    public ResponseEntity<List<EmpleadoResponseDTO>> porCargo(@PathVariable String cargo) {
        log.info("GET /api/v1/empleados/cargo/{}", cargo);
        return ResponseEntity.ok(svc.porCargo(cargo));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> crear(@Valid @RequestBody EmpleadoRequestDTO dto) {
        log.info("POST /api/v1/empleados");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody EmpleadoRequestDTO dto) {
        log.info("PUT /api/v1/empleados/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/cargo")
    public ResponseEntity<EmpleadoResponseDTO> actualizarCargo(@PathVariable Long id, @RequestParam @NotBlank String cargo) {
        log.info("PATCH /api/v1/empleados/{}/cargo", id);
        return ResponseEntity.ok(svc.actualizarCargo(id, cargo));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        log.info("DELETE /api/v1/empleados/{}", id);
        svc.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
