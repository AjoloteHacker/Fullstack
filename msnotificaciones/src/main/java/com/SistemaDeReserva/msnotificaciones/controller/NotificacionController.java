package com.SistemaDeReserva.msnotificaciones.controller;
import com.SistemaDeReserva.msnotificaciones.dto.*;
import com.SistemaDeReserva.msnotificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/notificaciones")
@RequiredArgsConstructor
public class NotificacionController {
    private final NotificacionService svc;

    @GetMapping
    public ResponseEntity<List<NotificacionResponseDTO>> todas() {
        log.info("GET /api/v1/notificaciones");
        return ResponseEntity.ok(svc.obtenerTodas());
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<NotificacionResponseDTO>> porCliente(@PathVariable Long idCliente) {
        log.info("GET /api/v1/notificaciones/cliente/{}", idCliente);
        return ResponseEntity.ok(svc.porCliente(idCliente));
    }

    @GetMapping("/cliente/{idCliente}/no-leidas")
    public ResponseEntity<List<NotificacionResponseDTO>> noLeidas(@PathVariable Long idCliente) {
        log.info("GET /api/v1/notificaciones/cliente/{}/no-leidas", idCliente);
        return ResponseEntity.ok(svc.noLeidas(idCliente));
    }

    @PostMapping
    public ResponseEntity<NotificacionResponseDTO> crear(@Valid @RequestBody NotificacionRequestDTO dto) {
        log.info("POST /api/v1/notificaciones");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PatchMapping("/{id}/leer")
    public ResponseEntity<NotificacionResponseDTO> leer(@PathVariable Long id) {
        log.info("PATCH /api/v1/notificaciones/{}/leer", id);
        return ResponseEntity.ok(svc.marcarLeida(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificacionResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody NotificacionRequestDTO dto) {
        log.info("PUT /api/v1/notificaciones/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/notificaciones/{}", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
