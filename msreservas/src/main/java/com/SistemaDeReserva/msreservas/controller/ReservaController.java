package com.SistemaDeReserva.msreservas.controller;
import com.SistemaDeReserva.msreservas.dto.*;
import com.SistemaDeReserva.msreservas.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService svc;

    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> todas() {
        log.info("GET /api/v1/reservas");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/reservas/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<ReservaResponseDTO>> porCliente(@PathVariable Long idCliente) {
        log.info("GET /api/v1/reservas/cliente/{}", idCliente);
        return ResponseEntity.ok(svc.porCliente(idCliente));
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crear(@Valid @RequestBody ReservaRequestDTO dto) {
        log.info("POST /api/v1/reservas");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ReservaRequestDTO dto) {
        log.info("PUT /api/v1/reservas/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ReservaResponseDTO> estado(@PathVariable Long id, @RequestParam String estado) {
        log.info("PATCH /api/v1/reservas/{}/estado", id);
        return ResponseEntity.ok(svc.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/reservas/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
