package com.SistemaDeReserva.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Clase de inicio de Spring Boot para levantar el Gateway
@SpringBootApplication
public class ApiGatewayApplication {
    // Metodo principal para arrancar la aplicacion
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
