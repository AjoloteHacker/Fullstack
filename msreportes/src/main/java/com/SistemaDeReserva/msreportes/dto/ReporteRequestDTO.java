package com.SistemaDeReserva.msreportes.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - ReporteRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msreportes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReporteRequestDTO {
    @NotBlank private String tipo;
    private String descripcion;
    private String datos;
}
