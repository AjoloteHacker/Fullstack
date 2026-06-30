package com.SistemaDeReserva.msempleados.controller;
import com.SistemaDeReserva.msempleados.dto.*;
import com.SistemaDeReserva.msempleados.service.EmpleadoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService svc;

    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> todos() {
        log.info("GET /api/v1/empleados");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/empleados/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/cargo/{cargo}")
    public ResponseEntity<List<EmpleadoResponseDTO>> porCargo(@PathVariable String cargo) {
        log.info("GET /api/v1/empleados/cargo/{}", cargo);
        return ResponseEntity.ok(svc.porCargo(cargo));
    }

    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> crear(@Valid @RequestBody EmpleadoRequestDTO dto) {
        log.info("POST /api/v1/empleados");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody EmpleadoRequestDTO dto) {
        log.info("PUT /api/v1/empleados/{}", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/cargo")
    public ResponseEntity<EmpleadoResponseDTO> actualizarCargo(@PathVariable Long id, @RequestParam @NotBlank String cargo) {
        log.info("PATCH /api/v1/empleados/{}/cargo", id);
        return ResponseEntity.ok(svc.actualizarCargo(id, cargo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        log.info("DELETE /api/v1/empleados/{}", id);
        svc.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
