package com.SistemaDeReserva.msnotificaciones.dto;
import jakarta.validation.constraints.*;
import lombok.*;
/**
 * DTO (Data Transfer Object) - NotificacionRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msnotificaciones.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class NotificacionRequestDTO {
    @NotNull private Long idCliente;
    @NotBlank private String tipo;
    @NotBlank @Size(max=1000) private String mensaje;
}
