package com.SistemaDeReserva.msclientes.controller;
import com.SistemaDeReserva.msclientes.dto.*;
import com.SistemaDeReserva.msclientes.service.ClienteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - ClienteController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msclientes. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService svc;

    // Obtiene la lista de todos los clientes activos
    /**
     * Obtiene todos los registros existentes en el microservicio msclientes.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> todos() {
        log.info("GET /api/v1/clientes");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    // Busca un cliente especifico por su ID
    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/clientes/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crear(@Valid @RequestBody ClienteRequestDTO dto) {
        log.info("POST /api/v1/clientes");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crearCliente(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO dto) {
        log.info("PUT /api/v1/clientes/{}", id);
        return ResponseEntity.ok(svc.actualizarCliente(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/telefono")
    public ResponseEntity<ClienteResponseDTO> actualizarTelefono(@PathVariable Long id, @RequestParam @NotBlank String telefono) {
        log.info("PATCH /api/v1/clientes/{}/telefono", id);
        return ResponseEntity.ok(svc.actualizarTelefono(id, telefono));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        log.info("DELETE /api/v1/clientes/{}", id);
        svc.desactivarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
