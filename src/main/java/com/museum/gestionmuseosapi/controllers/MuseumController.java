package com.museum.gestionmuseosapi.controllers;

import com.museum.gestionmuseosapi.models.Museo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/museum")
public class MuseumController {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public MuseumController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    @GetMapping({"", "/{query}"})
    public ResponseEntity<List<Museo>> searchMuseum(@PathVariable(required = false) String query) {
        
        try {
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

            String searchPattern = (query == null || query.isEmpty()) ? "%" : "%" + query + "%";

            List<Museo> queryResults = jdbcTemplate.query(sqlQuery, (rs, rowNum) -> 
                new Museo(
                    rs.getInt("museo_id"),
                    rs.getString("museo_nombre"),
                    rs.getString("direccion"),
                    rs.getString("codigo_postal"),
                    rs.getString("telefono"),
                    rs.getString("horario"),
                    rs.getString("tipo_museo"),
                    rs.getString("municipio")
                ),
                searchPattern
            );
            
            return ResponseEntity.ok(queryResults);
            
        } catch (Exception ex) {
            throw new RuntimeException("Error al buscar museos: " + ex.getMessage(), ex);
        }
    }
}
