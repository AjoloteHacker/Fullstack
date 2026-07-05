package com.SistemaDeReserva.msnotificaciones.controller;
import com.SistemaDeReserva.msnotificaciones.dto.*;
import com.SistemaDeReserva.msnotificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - NotificacionController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msnotificaciones. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {
    private final NotificacionService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msnotificaciones.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<NotificacionResponseDTO>> todas() {
        log.info("GET /api/v1/notificaciones");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<NotificacionResponseDTO>> porCliente(@PathVariable Long idCliente) {
        log.info("GET /api/v1/notificaciones/cliente/{}", idCliente);
        return ResponseEntity.ok(svc.porCliente(idCliente));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/cliente/{idCliente}/no-leidas")
    public ResponseEntity<List<NotificacionResponseDTO>> noLeidas(@PathVariable Long idCliente) {
        log.info("GET /api/v1/notificaciones/cliente/{}/no-leidas", idCliente);
        return ResponseEntity.ok(svc.noLeidas(idCliente));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<NotificacionResponseDTO> crear(@Valid @RequestBody NotificacionRequestDTO dto) {
        log.info("POST /api/v1/notificaciones");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/leer")
    public ResponseEntity<NotificacionResponseDTO> leer(@PathVariable Long id) {
        log.info("PATCH /api/v1/notificaciones/{}/leer", id);
        return ResponseEntity.ok(svc.marcarLeida(id));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<NotificacionResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody NotificacionRequestDTO dto) {
        log.info("PUT /api/v1/notificaciones/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/notificaciones/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
