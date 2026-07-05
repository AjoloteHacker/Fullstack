package com.SistemaDeReserva.msmenu.exception;
/**
 * Entidad de Dominio - PlatoNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Menu.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class PlatoNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public PlatoNotFoundException(Long id){super("Plato con ID "+id+" no encontrado");}
}
