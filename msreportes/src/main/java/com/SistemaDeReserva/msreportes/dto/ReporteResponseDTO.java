package com.SistemaDeReserva.msreportes.dto;
import lombok.*;
import java.time.LocalDateTime;
/**
 * DTO (Data Transfer Object) - ReporteResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msreportes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReporteResponseDTO {
    private Long idReporte;
    private String tipo,descripcion,datos;
    private LocalDateTime fechaGeneracion;
}
