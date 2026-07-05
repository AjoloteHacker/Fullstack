package com.SistemaDeReserva.msreservas.dto;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 * DTO (Data Transfer Object) - ReservaResponseDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msreservas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReservaResponseDTO {
    private Long idReserva,idCliente,idMesa;
    private LocalDate fechaReserva;
    private LocalTime horaInicio,horaFin;
    private Integer cantidadPersonas;
    private String estado,observaciones;
}
