package com.SistemaDeReserva.msinventario;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/**
 * Clase de Entrada Principal - MsInventarioApplication.java
 * 
 * Descripcion: Clase de inicio principal para arrancar la aplicación Spring Boot del microservicio msinventario.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@SpringBootApplication
public class MsInventarioApplication {
    /**
     * Ejecuta un proceso dentro de la capa arquitectonica.
     */
    public static void main(String[] args){SpringApplication.run(MsInventarioApplication.class,args);}
}
