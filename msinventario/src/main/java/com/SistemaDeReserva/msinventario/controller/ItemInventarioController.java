package com.SistemaDeReserva.msinventario.controller;
import com.SistemaDeReserva.msinventario.dto.*;
import com.SistemaDeReserva.msinventario.service.ItemInventarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
public class ItemInventarioController {

    private final ItemInventarioService svc;

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> todos() {
        log.info("GET /api/v1/inventario - Obteniendo todos los items");
        return ResponseEntity.ok(svc.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> porId(@PathVariable Long id) {
        log.info("GET /api/v1/inventario/{} - Obteniendo item por ID", id);
        return ResponseEntity.ok(svc.obtenerPorId(id));
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ItemResponseDTO>> stockBajo() {
        log.info("GET /api/v1/inventario/stock-bajo - Obteniendo items con stock bajo");
        return ResponseEntity.ok(svc.stockBajo());
    }

    @PostMapping
    public ResponseEntity<ItemResponseDTO> crear(@Valid @RequestBody ItemRequestDTO dto) {
        log.info("POST /api/v1/inventario - Creando nuevo item");
        return ResponseEntity.status(HttpStatus.CREATED).body(svc.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ItemRequestDTO dto) {
        log.info("PUT /api/v1/inventario/{} - Actualizando item", id);
        return ResponseEntity.ok(svc.actualizar(id, dto));
    }

    @PatchMapping("/{id}/cantidad")
    public ResponseEntity<ItemResponseDTO> ajustar(@PathVariable Long id, @RequestParam Integer cantidad) {
        log.info("PATCH /api/v1/inventario/{}/cantidad - Ajustando cantidad en {}", id, cantidad);
        return ResponseEntity.ok(svc.ajustarCantidad(id, cantidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/v1/inventario/{} - Eliminando item", id);
        svc.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
