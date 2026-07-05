package com.SistemaDeReserva.msinventario.controller;
import com.SistemaDeReserva.msinventario.dto.*;
import com.SistemaDeReserva.msinventario.service.ItemInventarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - ItemInventarioController.java
 * 
 * Descripcion: Controlador REST para el microservicio de msinventario. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
public class ItemInventarioController {

    private final ItemInventarioService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio msinventario.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> todos() {
        log.info("GET /api/v1/inventario - Obteniendo todos los items");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/inventario/{} - Obteniendo item por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ItemResponseDTO>> stockBajo() {
        log.info("GET /api/v1/inventario/stock-bajo - Obteniendo items con stock bajo");
        return ResponseEntity.ok(svc.stockBajo());
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<ItemResponseDTO> crear(@Valid @RequestBody ItemRequestDTO dto) {
        log.info("POST /api/v1/inventario - Creando nuevo item");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ItemRequestDTO dto) {
        log.info("PUT /api/v1/inventario/{} - Actualizando item", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/cantidad")
    public ResponseEntity<ItemResponseDTO> ajustar(@PathVariable Long id, @RequestParam Integer cantidad) {
        log.info("PATCH /api/v1/inventario/{}/cantidad - Ajustando cantidad en {}", id, cantidad);
        return ResponseEntity.ok(svc.ajustarCantidad(id, cantidad));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/inventario/{} - Eliminando item", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
