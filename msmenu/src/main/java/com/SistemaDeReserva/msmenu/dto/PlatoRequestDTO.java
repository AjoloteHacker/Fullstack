package com.SistemaDeReserva.msmenu.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
/**
 * DTO (Data Transfer Object) - PlatoRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msmenu.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PlatoRequestDTO {
    @NotBlank private String nombre;
    private String descripcion;
    @NotNull @DecimalMin(value="0.0",inclusive=false) private BigDecimal precio;
    @NotBlank private String categoria;
}
