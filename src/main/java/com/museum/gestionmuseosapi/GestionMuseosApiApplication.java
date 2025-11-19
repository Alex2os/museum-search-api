package com.museum.gestionmuseosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestionMuseosApiApplication {
    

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
