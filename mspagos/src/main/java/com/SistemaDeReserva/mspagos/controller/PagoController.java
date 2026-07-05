package com.SistemaDeReserva.mspagos.controller;
import com.SistemaDeReserva.mspagos.dto.*;
import com.SistemaDeReserva.mspagos.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST - PagoController.java
 * 
 * Descripcion: Controlador REST para el microservicio de mspagos. Proporciona endpoints para la API pública.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/pagos")
@RequiredArgsConstructor
public class PagoController {
    private final PagoService svc;

    /**
     * Obtiene todos los registros existentes en el microservicio mspagos.
     * @return ResponseEntity con la lista de elementos
     */
    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> todos() {
        log.info("GET /api/v1/pagos");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    /**
     * Busca y retorna un registro especifico por su identificador unico.
     * @param id identificador unico del registro
     * @return ResponseEntity con los detalles del registro
     */
    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/pagos/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @GetMapping("/reserva/{idReserva}")
    public ResponseEntity<List<PagoResponseDTO>> porReserva(@PathVariable Long idReserva) {
        log.info("GET /api/v1/pagos/reserva/{}", idReserva);
        return ResponseEntity.ok(svc.porReserva(idReserva));
    }

    /**
     * Registra y crea un nuevo elemento en la base de datos.
     * @param dto datos de creacion encapsulados en el DTO
     * @return ResponseEntity con el registro creado
     */
    @PostMapping
    public ResponseEntity<PagoResponseDTO> crear(@Valid @RequestBody PagoRequestDTO dto) {
        log.info("POST /api/v1/pagos");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<PagoResponseDTO> confirmar(@PathVariable Long id) {
        log.info("PATCH /api/v1/pagos/{}/confirmar", id);
        return ResponseEntity.ok(svc.confirmar(id));
    }

    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    @PatchMapping("/{id}/anular")
    public ResponseEntity<PagoResponseDTO> anular(@PathVariable Long id) {
        log.info("PATCH /api/v1/pagos/{}/anular", id);
        return ResponseEntity.ok(svc.anular(id));
    }

    /**
     * Actualiza un registro existente identificado por su ID.
     * @param id identificador del elemento
     * @param dto nuevos datos del registro
     * @return ResponseEntity con el registro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PagoRequestDTO dto) {
        log.info("PUT /api/v1/pagos/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    /**
     * Elimina o desactiva logicamente un registro por su identificador unico.
     * @param id identificador unico a eliminar
     * @return ResponseEntity indicando el exito de la operacion (No Content)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/pagos/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
