package com.SistemaDeReserva.msempleados.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - EmpleadoRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msempleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class EmpleadoRequestDTO {
    @NotBlank @Size(min=2,max=100) private String nombre;
    @NotBlank @Size(min=2,max=100) private String apellido;
    @NotBlank private String cargo;
    @NotBlank @Email private String email;
    @NotBlank @Pattern(regexp="^[+]?[0-9]{8,15}$") private String telefono;
}
