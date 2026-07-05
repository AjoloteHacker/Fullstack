package com.SistemaDeReserva.msreservas.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 * DTO (Data Transfer Object) - ReservaRequestDTO.java
 * 
 * Descripcion: Objeto de transferencia de datos (DTO) para la comunicación del microservicio msreservas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReservaRequestDTO {
    @NotNull private Long idCliente;
    @NotNull private Long idMesa;
    @NotNull private LocalDate fechaReserva;
    @NotNull private LocalTime horaInicio;
    @NotNull private LocalTime horaFin;
    @NotNull @Min(1) @Max(20) private Integer cantidadPersonas;
    private String observaciones;
}
