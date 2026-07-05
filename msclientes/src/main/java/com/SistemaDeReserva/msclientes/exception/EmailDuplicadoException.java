package com.SistemaDeReserva.msclientes.exception;
/**
 * Entidad de Dominio - EmailDuplicadoException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Clientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class EmailDuplicadoException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public EmailDuplicadoException(String email){super("Email "+email+" ya registrado");}
}
