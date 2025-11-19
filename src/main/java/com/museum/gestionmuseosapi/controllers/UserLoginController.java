package com.museum.gestionmuseosapi.controllers;

import com.museum.gestionmuseosapi.models.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador para login de usuarios
 * Equivalente a UserLoginController.cs
 * 
 * Este controlador maneja la autenticación de usuarios.
 * La ruta base es /api/userlogin
 */
@RestController
@RequestMapping("/api/userlogin")
public class UserLoginController {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public UserLoginController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    /**
     * Endpoint para login de usuario
     * POST /api/userlogin/login
     * 
     * @param request Objeto con username y password
     * @return JSON con success (true/false), role y mensaje de error si aplica
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Ejecutar query para verificar credenciales
            Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM usuario WHERE nombre_usuario = ? AND contrasena = ?",
                Integer.class,
                request.getUsername(),
                request.getPassword()
            );
            
            // Si se encontró el usuario (count > 0)
            if (count != null && count > 0) {
                response.put("success", true);
                response.put("role", "user");
                return ResponseEntity.ok(response);
            } else {
                // Credenciales incorrectas
                response.put("success", false);
                response.put("message", "Error. Los datos introducidos son erróneos.");
                return ResponseEntity.ok(response);
            }
            
        } catch (Exception ex) {
            // Error en el servidor
            response.put("success", false);
            response.put("message", "Error en el servidor: " + ex.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
