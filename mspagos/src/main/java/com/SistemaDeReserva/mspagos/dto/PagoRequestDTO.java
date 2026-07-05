package com.SistemaDeReserva.mspagos.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
/**
 * DTO (Data Transfer Object) - PagoRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio mspagos.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PagoRequestDTO {
    @NotNull private Long idReserva;
    @NotNull @DecimalMin(value="0.0",inclusive=false) private BigDecimal monto;
    @NotBlank private String metodoPago;
}
