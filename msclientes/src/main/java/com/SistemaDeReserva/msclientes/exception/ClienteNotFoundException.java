package com.SistemaDeReserva.msclientes.exception;
/**
 * Entidad de Dominio - ClienteNotFoundException.java
 * 
 * Descripcion: Entidad JPA que mapea la tabla de base de datos para la gestión del dominio Clientes.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
public class ClienteNotFoundException extends RuntimeException {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ClienteNotFoundException(Long id){super("Cliente con ID "+id+" no encontrado");}
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public ClienteNotFoundException(String msg){super(msg);}
}
