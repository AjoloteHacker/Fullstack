package com.SistemaDeReserva.msreservas.exception;
/**
 * Entidad de Dominio - ReservaNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Reservas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class ReservaNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ReservaNotFoundException(Long id){super("Reserva con ID "+id+" no encontrada");}
}
