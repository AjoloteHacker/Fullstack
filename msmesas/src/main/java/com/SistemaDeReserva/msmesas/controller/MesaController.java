package com.SistemaDeReserva.msmesas.controller;
import com.SistemaDeReserva.msmesas.dto.*;
import com.SistemaDeReserva.msmesas.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService svc;

    @GetMapping
    public ResponseEntity<List<MesaResponseDTO>> todas() {
        log.info("GET /api/v1/mesas - Obteniendo todas las mesas");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<MesaResponseDTO>> disponibles() {
        log.info("GET /api/v1/mesas/disponibles - Obteniendo mesas disponibles");
        return ResponseEntity.ok(svc.disponibles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/mesas/{} - Obteniendo mesa por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<MesaResponseDTO> crear(@Valid @RequestBody MesaRequestDTO dto) {
        log.info("POST /api/v1/mesas - Creando nueva mesa");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MesaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody MesaRequestDTO dto) {
        log.info("PUT /api/v1/mesas/{} - Actualizando mesa", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<MesaResponseDTO> disponibilidad(@PathVariable Long id, @RequestParam Boolean disponible) {
        log.info("PATCH /api/v1/mesas/{}/disponibilidad - Cambiando disponibilidad a {}", id, disponible);
        return ResponseEntity.ok(svc.cambiarDisponibilidad(id, disponible));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/mesas/{} - Eliminando mesa", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
