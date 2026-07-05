package com.SistemaDeReserva.msnotificaciones.dto;
import lombok.*;
import java.time.LocalDateTime;
/**
 * DTO (Data Transfer Object) - NotificacionResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msnotificaciones.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class NotificacionResponseDTO {
    private Long idNotificacion,idCliente;
    private String tipo,mensaje;
    private LocalDateTime fechaEnvio;
    private Boolean leida;
}
