package com.SistemaDeReserva.msmesas.dto;
import lombok.*;
/**
 * DTO (Data Transfer Object) - MesaResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msmesas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MesaResponseDTO {
    private Long idMesa;
    private Integer numero,capacidad;
    private String ubicacion;
    private Boolean disponible;
}
