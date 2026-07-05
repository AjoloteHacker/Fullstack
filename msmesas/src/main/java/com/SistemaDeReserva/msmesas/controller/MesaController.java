package com.SistemaDeReserva.msmesas.controller;
import com.SistemaDeReserva.msmesas.dto.*;
import com.SistemaDeReserva.msmesas.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - MesaController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msmesas. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msmesas.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<MesaResponseDTO>> todas() {
        log.info("GET /api/v1/mesas - Obteniendo todas las mesas");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<MesaResponseDTO>> disponibles() {
        log.info("GET /api/v1/mesas/disponibles - Obteniendo mesas disponibles");
        return ResponseEntity.ok(svc.disponibles());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/mesas/{} - Obteniendo mesa por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<MesaResponseDTO> crear(@Valid @RequestBody MesaRequestDTO dto) {
        log.info("POST /api/v1/mesas - Creando nueva mesa");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody MesaRequestDTO dto) {
        log.info("PUT /api/v1/mesas/{} - Actualizando mesa", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<MesaResponseDTO> disponibilidad(@PathVariable Long id, @RequestParam Boolean disponible) {
        log.info("PATCH /api/v1/mesas/{}/disponibilidad - Cambiando disponibilidad a {}", id, disponible);
        return ResponseEntity.ok(svc.cambiarDisponibilidad(id, disponible));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/mesas/{} - Eliminando mesa", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
