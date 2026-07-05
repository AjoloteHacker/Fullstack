package com.SistemaDeReserva.msinventario.exception;
/**
 * Entidad de Dominio - ItemNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Inventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class ItemNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ItemNotFoundException(Long id){super("Item con ID "+id+" no encontrado en inventario");}
}
