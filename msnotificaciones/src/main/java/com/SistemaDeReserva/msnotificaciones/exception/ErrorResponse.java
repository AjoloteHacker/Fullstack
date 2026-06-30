package com.SistemaDeReserva.msnotificaciones.exception;

import lombok.*;
import java.time.LocalDateTime;

@Data @Builder
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String mensaje;
    private String path;
}