package com.SistemaDeReserva.msempleados;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/**
 * Clase de Entrada Principal - MsEmpleadosApplication.java
 * 
 * Descripcion: Clase de inicio principal para arrancar la aplicación Spring Boot del microservicio msempleados.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@SpringBootApplication
public class MsEmpleadosApplication {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public static void main(String[] args){SpringApplication.run(MsEmpleadosApplication.class,args);}
}
