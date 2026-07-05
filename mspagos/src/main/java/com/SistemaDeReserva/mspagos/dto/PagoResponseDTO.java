package com.SistemaDeReserva.mspagos.dto;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
/**
 * DTO (Data Transfer Object) - PagoResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio mspagos.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PagoResponseDTO {
    private Long idPago,idReserva;
    private BigDecimal monto;
    private String metodoPago,estado;
    private LocalDateTime fechaPago;
}
