package com.SistemaDeReserva.msempleados.dto;
import lombok.*;
/**
 * DTO (Data Transfer Object) - EmpleadoResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msempleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class EmpleadoResponseDTO {
    private Long idEmpleado;
    private String nombre,apellido,cargo,email,telefono;
    private Boolean activo;
}
