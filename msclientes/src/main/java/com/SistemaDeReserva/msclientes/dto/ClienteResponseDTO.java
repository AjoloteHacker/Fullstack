package com.SistemaDeReserva.msclientes.dto;
import lombok.*;
/**
 * DTO (Data Transfer Object) - ClienteResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msclientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ClienteResponseDTO {
    private Long idCliente;
    private String nombre,apellido,email,telefono;
    private Boolean activo;
}
