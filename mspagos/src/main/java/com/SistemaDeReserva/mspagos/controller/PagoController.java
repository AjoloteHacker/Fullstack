package com.SistemaDeReserva.mspagos.controller;
import com.SistemaDeReserva.mspagos.dto.*;
import com.SistemaDeReserva.mspagos.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/pagos")
@RequiredArgsConstructor
public class PagoController {
    private final PagoService svc;

    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> todos() {
        log.info("GET /api/v1/pagos");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/pagos/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/reserva/{idReserva}")
    public ResponseEntity<List<PagoResponseDTO>> porReserva(@PathVariable Long idReserva) {
        log.info("GET /api/v1/pagos/reserva/{}", idReserva);
        return ResponseEntity.ok(svc.porReserva(idReserva));
    }

    @PostMapping
    public ResponseEntity<PagoResponseDTO> crear(@Valid @RequestBody PagoRequestDTO dto) {
        log.info("POST /api/v1/pagos");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<PagoResponseDTO> confirmar(@PathVariable Long id) {
        log.info("PATCH /api/v1/pagos/{}/confirmar", id);
        return ResponseEntity.ok(svc.confirmar(id));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<PagoResponseDTO> anular(@PathVariable Long id) {
        log.info("PATCH /api/v1/pagos/{}/anular", id);
        return ResponseEntity.ok(svc.anular(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PagoRequestDTO dto) {
        log.info("PUT /api/v1/pagos/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/pagos/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
