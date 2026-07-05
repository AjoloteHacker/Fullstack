package com.SistemaDeReserva.msreportes.controller;
import com.SistemaDeReserva.msreportes.dto.*;
import com.SistemaDeReserva.msreportes.service.ReporteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - ReporteController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msreportes. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/reportes")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msreportes.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<ReporteResponseDTO>> todos() {
        log.info("GET /api/v1/reportes");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/reportes/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ReporteResponseDTO>> porTipo(@PathVariable String tipo) {
        log.info("GET /api/v1/reportes/tipo/{}", tipo);
        return ResponseEntity.ok(svc.porTipo(tipo));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<ReporteResponseDTO> crear(@Valid @RequestBody ReporteRequestDTO dto) {
        log.info("POST /api/v1/reportes");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ReporteRequestDTO dto) {
        log.info("PUT /api/v1/reportes/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/tipo")
    public ResponseEntity<ReporteResponseDTO> actualizarTipo(@PathVariable Long id, @RequestParam String tipo) {
        log.info("PATCH /api/v1/reportes/{}/tipo", id);
        return ResponseEntity.ok(svc.actualizarTipo(id, tipo));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/reportes/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
