package com.SistemaDeReserva.msreportes.controller;
import com.SistemaDeReserva.msreportes.dto.*;
import com.SistemaDeReserva.msreportes.service.ReporteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/reportes")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService svc;

    @GetMapping
    public ResponseEntity<List<ReporteResponseDTO>> todos() {
        log.info("GET /api/v1/reportes");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/reportes/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ReporteResponseDTO>> porTipo(@PathVariable String tipo) {
        log.info("GET /api/v1/reportes/tipo/{}", tipo);
        return ResponseEntity.ok(svc.porTipo(tipo));
    }

    @PostMapping
    public ResponseEntity<ReporteResponseDTO> crear(@Valid @RequestBody ReporteRequestDTO dto) {
        log.info("POST /api/v1/reportes");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ReporteRequestDTO dto) {
        log.info("PUT /api/v1/reportes/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/tipo")
    public ResponseEntity<ReporteResponseDTO> actualizarTipo(@PathVariable Long id, @RequestParam String tipo) {
        log.info("PATCH /api/v1/reportes/{}/tipo", id);
        return ResponseEntity.ok(svc.actualizarTipo(id, tipo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/reportes/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
