package com.SistemaDeReserva.msnotificaciones.exception;
/**
 * Entidad de Dominio - NotificacionNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Notificaciones.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class NotificacionNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public NotificacionNotFoundException(Long id){super("Notificacion con ID "+id+" no encontrada");}
}
