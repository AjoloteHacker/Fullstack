package com.SistemaDeReserva.msmesas.exception;
/**
 * Entidad de Dominio - MesaNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Mesas.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class MesaNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public MesaNotFoundException(Long id){super("Mesa con ID "+id+" no encontrada");}
}
