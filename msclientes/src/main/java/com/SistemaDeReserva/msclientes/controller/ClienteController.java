package com.SistemaDeReserva.msclientes.controller;
import com.SistemaDeReserva.msclientes.dto.*;
import com.SistemaDeReserva.msclientes.service.ClienteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService svc;

    // Obtiene la lista de todos los clientes activos
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> todos() {
        log.info("GET /api/v1/clientes");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    // Busca un cliente especifico por su ID
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/clientes/{}", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crear(@Valid @RequestBody ClienteRequestDTO dto) {
        log.info("POST /api/v1/clientes");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crearCliente(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO dto) {
        log.info("PUT /api/v1/clientes/{}", id);
        return ResponseEntity.ok(svc.actualizarCliente(id, dto));
    }

    @PatchMapping("/{id}/telefono")
    public ResponseEntity<ClienteResponseDTO> actualizarTelefono(@PathVariable Long id, @RequestParam @NotBlank String telefono) {
        log.info("PATCH /api/v1/clientes/{}/telefono", id);
        return ResponseEntity.ok(svc.actualizarTelefono(id, telefono));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Long id) {
        log.info("DELETE /api/v1/clientes/{}", id);
        svc.desactivarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
