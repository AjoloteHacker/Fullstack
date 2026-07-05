package com.SistemaDeReserva.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase de inicio de Spring Boot para levantar el Gateway
/**
 * Clase de Entrada Principal - ApiGatewayApplication.java
 * 
 * Descripcion: Clase de inicio principal para arrancar la aplicación Spring Boot del microservicio api-gateway.
 * 
 * @author Sistema de Reservas de Restaurante
 * @version 1.0.0
 */
@SpringBootApplication
public class ApiGatewayApplication {
    // Metodo principal para arrancar la aplicacion
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
