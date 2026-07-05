package com.SistemaDeReserva.msreservas.controller;
import com.SistemaDeReserva.msreservas.dto.*;
import com.SistemaDeReserva.msreservas.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - ReservaController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msreservas. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msreservas.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> todas() {
        log.info("GET /api/v1/reservas");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/reservas/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<ReservaResponseDTO>> porCliente(@PathVariable Long idCliente) {
        log.info("GET /api/v1/reservas/cliente/{}", idCliente);
        return ResponseEntity.ok(svc.porCliente(idCliente));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crear(@Valid @RequestBody ReservaRequestDTO dto) {
        log.info("POST /api/v1/reservas");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ReservaRequestDTO dto) {
        log.info("PUT /api/v1/reservas/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Realiza una modificacion parcial sobre un atributo especifico del registro.
     * @param id identificador del registro
     * @return ResponseEntity con el registro modificado
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<ReservaResponseDTO> estado(@PathVariable Long id, @RequestParam String estado) {
        log.info("PATCH /api/v1/reservas/{}/estado", id);
        return ResponseEntity.ok(svc.cambiarEstado(id, estado));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/reservas/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
