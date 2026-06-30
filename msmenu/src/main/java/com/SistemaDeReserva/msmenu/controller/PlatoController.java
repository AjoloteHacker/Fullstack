package com.SistemaDeReserva.msmenu.controller;
import com.SistemaDeReserva.msmenu.dto.*;
import com.SistemaDeReserva.msmenu.service.PlatoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/menu")
@RequiredArgsConstructor
public class PlatoController {

    private final PlatoService svc;

    @GetMapping
    public ResponseEntity<List<PlatoResponseDTO>> todos() {
        log.info("GET /api/v1/menu - Obteniendo todos los platos");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<PlatoResponseDTO>> disponibles() {
        log.info("GET /api/v1/menu/disponibles - Obteniendo platos disponibles");
        return ResponseEntity.ok(svc.disponibles());
    }

    @GetMapping("/categoria/{cat}")
    public ResponseEntity<List<PlatoResponseDTO>> porCategoria(@PathVariable String cat) {
        log.info("GET /api/v1/menu/categoria/{} - Obteniendo platos por categoria", cat);
        return ResponseEntity.ok(svc.porCategoria(cat));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/menu/{} - Obteniendo plato por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<PlatoResponseDTO> crear(@Valid @RequestBody PlatoRequestDTO dto) {
        log.info("POST /api/v1/menu - Creando nuevo plato");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlatoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PlatoRequestDTO dto) {
        log.info("PUT /api/v1/menu/{} - Actualizando plato", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<PlatoResponseDTO> disponibilidad(@PathVariable Long id, @RequestParam Boolean disponible) {
        log.info("PATCH /api/v1/menu/{}/disponibilidad - Cambiando disponibilidad a {}", id, disponible);
        return ResponseEntity.ok(svc.cambiarDisponibilidad(id, disponible));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/menu/{} - Eliminando plato", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
