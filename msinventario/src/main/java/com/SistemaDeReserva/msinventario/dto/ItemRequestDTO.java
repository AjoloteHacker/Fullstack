package com.SistemaDeReserva.msinventario.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - ItemRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msinventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ItemRequestDTO {
    @NotBlank private String nombre;
    private String descripcion;
    @NotNull @Min(0) private Integer cantidad;
    @NotBlank private String unidad;
    @NotNull @Min(0) private Integer stockMinimo;
}
