package com.museum.gestionmuseosapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/**
 * Test básico para verificar que el contexto de Spring Boot se carga correctamente
 */
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:postgresql://localhost:5432/test_db",
    "spring.datasource.username=test",
    "spring.datasource.password=test",
    "app.authorized.role=admin",
    "app.action.erase.museum=erase",
    "app.action.get.users=getusers"
})
class GestionMuseosApiApplicationTests {

    @Test
    void contextLoads() {
        // Este test verifica que el contexto de Spring Boot se carga sin errores
    }

}
