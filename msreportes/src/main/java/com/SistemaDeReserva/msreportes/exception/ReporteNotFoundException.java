package com.SistemaDeReserva.msreportes.exception;
/**
 * Entidad de Dominio - ReporteNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Reportes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class ReporteNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ReporteNotFoundException(Long id){super("Reporte con ID "+id+" no encontrado");}
}
