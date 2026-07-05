package com.SistemaDeReserva.msinventario.dto;
import lombok.*;
/**
 * DTO (Data Transfer Object) - ItemResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msinventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ItemResponseDTO {
    private Long idItem;
    private String nombre,descripcion,unidad;
    private Integer cantidad,stockMinimo;
    private Boolean stockBajo;
}
