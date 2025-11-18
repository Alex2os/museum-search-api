package com.museum.gestionmuseosapi.controllers;

import com.museum.gestionmuseosapi.models.Museo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para búsqueda de museos
 * Equivalente a MuseumController.cs
 * 
 * Este controlador maneja las consultas de búsqueda de museos.
 * La ruta base es /api/museum
 */
@RestController
@RequestMapping("/api/museum")
public class MuseumController {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    /**
     * Búsqueda de museos por nombre
     * GET /api/museum/{query}
     * GET /api/museum (busca todos si no hay query)
     * 
     * @param query Texto a buscar en el nombre del museo (case-insensitive)
     * @return Lista de museos que coinciden con la búsqueda
     */
    @GetMapping({"", "/{query}"})
    public ResponseEntity<List<Museo>> searchMuseum(@PathVariable(required = false) String query) {
        
        List<Museo> queryResults = new ArrayList<>();
        
        try {
            // Query SQL para obtener todos los parámetros del museo
            // Incluye JOINs para obtener los nombres de tipo_museo y municipio
            // en lugar de solo los IDs
            String sqlQuery = """
                SELECT 
                    m.museo_id,
                    m.nombre AS museo_nombre,
                    m.direccion,
                    m.codigo_postal,
                    m.telefono,
                    m.horario,
                    tm.tipo AS tipo_museo,
                    u.nombre AS municipio
                FROM museo m
                JOIN tipo_museo tm 
                    ON m.tipo_museo_id = tm.tipo_museo_id
                JOIN municipio u
                    ON m.municipio_id = u.municipio_id
                WHERE m.nombre ILIKE ?
                """;
            
            // Si no hay query, buscar todos (%)
            String searchPattern = (query == null || query.isEmpty()) ? "%" : "%" + query + "%";
            
            // Ejecutar query y mapear resultados
            queryResults = jdbcTemplate.query(sqlQuery, new Object[]{searchPattern}, (rs, rowNum) -> {
                return new Museo(
                    rs.getInt("museo_id"),
                    rs.getString("museo_nombre"),
                    rs.getString("direccion"),
                    rs.getString("codigo_postal"),
                    rs.getString("telefono"),
                    rs.getString("horario"),
                    rs.getString("tipo_museo"),
                    rs.getString("municipio")
                );
            });
            
        } catch (Exception ex) {
            // En caso de error, lanzar excepción
            throw new RuntimeException("Error al buscar museos: " + ex.getMessage(), ex);
        }
        
        // Retornar resultados como JSON
        return ResponseEntity.ok(queryResults);
    }
}
