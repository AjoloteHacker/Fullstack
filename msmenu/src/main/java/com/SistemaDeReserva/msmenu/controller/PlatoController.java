package com.SistemaDeReserva.msmenu.controller;
import com.SistemaDeReserva.msmenu.dto.*;
import com.SistemaDeReserva.msmenu.service.PlatoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - PlatoController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msmenu. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/menu")
@RequiredArgsConstructor
public class PlatoController {

    private final PlatoService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msmenu.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<PlatoResponseDTO>> todos() {
        log.info("GET /api/v1/menu - Obteniendo todos los platos");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<PlatoResponseDTO>> disponibles() {
        log.info("GET /api/v1/menu/disponibles - Obteniendo platos disponibles");
        return ResponseEntity.ok(svc.disponibles());
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/categoria/{cat}")
    public ResponseEntity<List<PlatoResponseDTO>> porCategoria(@PathVariable String cat) {
        log.info("GET /api/v1/menu/categoria/{} - Obteniendo platos por categoria", cat);
        return ResponseEntity.ok(svc.porCategoria(cat));
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/menu/{} - Obteniendo plato por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<PlatoResponseDTO> crear(@Valid @RequestBody PlatoRequestDTO dto) {
        log.info("POST /api/v1/menu - Creando nuevo plato");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PlatoRequestDTO dto) {
        log.info("PUT /api/v1/menu/{} - Actualizando plato", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<PlatoResponseDTO> disponibilidad(@PathVariable Long id, @RequestParam Boolean disponible) {
        log.info("PATCH /api/v1/menu/{}/disponibilidad - Cambiando disponibilidad a {}", id, disponible);
        return ResponseEntity.ok(svc.cambiarDisponibilidad(id, disponible));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/menu/{} - Eliminando plato", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
