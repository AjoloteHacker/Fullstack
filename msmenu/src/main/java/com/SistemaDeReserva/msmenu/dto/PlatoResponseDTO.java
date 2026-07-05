package com.SistemaDeReserva.msmenu.dto;
import lombok.*;
import java.math.BigDecimal;
/**
 * DTO (Data Transfer Object) - PlatoResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msmenu.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class PlatoResponseDTO {
    private Long idPlato;
    private String nombre,descripcion,categoria;
    private BigDecimal precio;
    private Boolean disponible;
}
