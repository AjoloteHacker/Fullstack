package com.SistemaDeReserva.msempleados.exception;
/**
 * Entidad de Dominio - EmpleadoNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Empleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class EmpleadoNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public EmpleadoNotFoundException(Long id){super("Empleado con ID "+id+" no encontrado");}
}
