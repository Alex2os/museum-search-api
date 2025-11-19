package com.museum.gestionmuseosapi.controllers;

import com.museum.gestionmuseosapi.models.EraseMuseumRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador para eliminar museos
 * Equivalente a EraseMuseumController.cs
 * 
 * Este controlador maneja la eliminación de museos con validación de permisos.
 * La ruta base es /api/erasemuseum
 */
@RestController
@RequestMapping("/api/erasemuseum")
public class EraseMuseumController {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Value("${app.authorized.role}")
    private String authorizedRole;
    
    @Value("${app.action.erase.museum}")
    private String eraseMuseumAction;
    
    @Autowired
    public EraseMuseumController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    /**
     * Endpoint para eliminar un museo
     * POST /api/erasemuseum/erase
     * 
     * @param request Objeto con role, action y museo_id
     * @return JSON con success, message y detalles de la operación
     */
    @PostMapping("/erase")
    public ResponseEntity<Map<String, Object>> eraseMuseum(@RequestBody EraseMuseumRequest request) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validar rol y acción
            if (!request.validateRole(authorizedRole) || !request.validateAction(eraseMuseumAction)) {
                response.put("success", false);
                response.put("action", "denied");
                return ResponseEntity.ok(response);
            }
            
            // Query para eliminar el museo
            String sqlQuery = "DELETE FROM museo WHERE museo_id = ?";
            
            // Ejecutar query y obtener número de filas afectadas
            int affectedRows = jdbcTemplate.update(sqlQuery, request.getMuseoId());
            
            // Verificar si se eliminó algún registro
            if (affectedRows == 0) {
                response.put("success", false);
                response.put("message", "The query has not been executed correctly.");
                response.put("museum_id", request.getMuseoId());
                return ResponseEntity.ok(response);
            } else {
                response.put("success", true);
                response.put("message", "The query has been executed correctly. Erased (1) museum.");
                response.put("rows_affected", affectedRows);
                return ResponseEntity.ok(response);
            }
            
        } catch (Exception ex) {
            // Error en el servidor
            response.put("success", false);
            response.put("message", "Error: " + ex.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
