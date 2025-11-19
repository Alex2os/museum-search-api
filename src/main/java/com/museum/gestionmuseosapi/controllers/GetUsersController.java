package com.museum.gestionmuseosapi.controllers;

import com.museum.gestionmuseosapi.models.GetUsersRequest;
import com.museum.gestionmuseosapi.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador para obtener lista de usuarios
 * Equivalente a GetUsersController.cs
 * 
 * Este controlador maneja la obtención de usuarios con validación de permisos.
 * La ruta base es /api/getusers
 */
@RestController
@RequestMapping("/api/getusers")
public class GetUsersController {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Value("${app.authorized.role}")
    private String authorizedRole;
    
    @Value("${app.action.get.users}")
    private String getUsersAction;
    
    @Autowired
    public GetUsersController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    /**
     * Endpoint para obtener lista de usuarios
     * POST /api/getusers/getusers
     * 
     * @param request Objeto con role y action para validación
     * @return Lista de usuarios o mensaje de error
     */
    @PostMapping("/getusers")
    public ResponseEntity<?> getUsers(@RequestBody GetUsersRequest request) {
        
        // Validar rol y acción
        if (!request.validateRole(authorizedRole) || !request.validateAction(getUsersAction)) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("action", "denied");
            return ResponseEntity.ok(response);
        }
        
        try {
            // Query para obtener usuarios (sin password por seguridad)
            String sqlQuery = "SELECT usuario_id, nombre_usuario, correo FROM usuario";
            
            // Ejecutar query y mapear resultados
            List<Usuario> usersObtained = jdbcTemplate.query(sqlQuery, (rs, rowNum) -> 
                new Usuario(
                    rs.getInt("usuario_id"),
                    rs.getString("nombre_usuario"),
                    rs.getString("correo")
                )
            );
            
            // Retornar lista de usuarios
            return ResponseEntity.ok(usersObtained);
            
        } catch (Exception ex) {
            // Error en el servidor
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Error: " + ex.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
