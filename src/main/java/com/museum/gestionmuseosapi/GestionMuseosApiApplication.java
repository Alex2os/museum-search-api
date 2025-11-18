package com.museum.gestionmuseosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot
 * Equivalente a Program.cs en el proyecto C#
 * 
 * Esta clase inicia la aplicación y configura Spring Boot automáticamente.
 * 
 * @SpringBootApplication es una anotación de conveniencia que agrega:
 * - @Configuration: Marca la clase como fuente de definiciones de beans
 * - @EnableAutoConfiguration: Habilita la configuración automática de Spring Boot
 * - @ComponentScan: Escanea componentes en el paquete actual y subpaquetes
 */
@SpringBootApplication
public class GestionMuseosApiApplication {
    
    /**
     * Método principal que inicia la aplicación Spring Boot
     * 
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(GestionMuseosApiApplication.class, args);
        
        System.out.println("==============================================");
        System.out.println("Gestión Museos API - Spring Boot Application");
        System.out.println("==============================================");
        System.out.println("Aplicación iniciada correctamente");
        System.out.println("Swagger UI disponible en: http://localhost:8080/swagger-ui.html");
        System.out.println("OpenAPI docs en: http://localhost:8080/openapi/v1.json");
        System.out.println("==============================================");
    }
}
