package com.SistemaDeReserva.msmesas.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - MesaRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msmesas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class MesaRequestDTO {
    @NotNull @Min(1) private Integer numero;
    @NotNull @Min(1) @Max(20) private Integer capacidad;
    @NotBlank private String ubicacion;
}
