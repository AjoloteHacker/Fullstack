package com.SistemaDeReserva.mspedidos.controller;
import com.SistemaDeReserva.mspedidos.dto.*;
import com.SistemaDeReserva.mspedidos.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService svc;

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> todos() {
        log.info("GET /api/v1/pedidos");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/pedidos/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/reserva/{idReserva}")
    public ResponseEntity<List<PedidoResponseDTO>> porReserva(@PathVariable Long idReserva) {
        log.info("GET /api/v1/pedidos/reserva/{}", idReserva);
        return ResponseEntity.ok(svc.porReserva(idReserva));
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> crear(@Valid @RequestBody PedidoRequestDTO dto) {
        log.info("POST /api/v1/pedidos");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PedidoRequestDTO dto) {
        log.info("PUT /api/v1/pedidos/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponseDTO> estado(@PathVariable Long id, @RequestParam String estado) {
        log.info("PATCH /api/v1/pedidos/{}/estado", id);
        return ResponseEntity.ok(svc.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/pedidos/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
