package com.SistemaDeReserva.msclientes.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - ClienteRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msclientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ClienteRequestDTO {
    @NotBlank @Size(min=2,max=100) private String nombre;
    @NotBlank @Size(min=2,max=100) private String apellido;
    @NotBlank @Email private String email;
    @NotBlank @Pattern(regexp="^[+]?[0-9]{8,15}$") private String telefono;
}
