package com.museum.gestionmuseosapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Modelo de solicitud para borrar un museo
 * Incluye validación de rol y acción
 */
public class EraseMuseumRequest {
    
    @JsonProperty("role")
    private String role;
    
    @JsonProperty("action")
    private String action;
    
    @JsonProperty("museo_id")
    private int museoId;
    
    // Constructor sin parámetros
    public EraseMuseumRequest() {
    }
    
    public EraseMuseumRequest(String role, String action, int museoId) {
        this.role = role;
        this.action = action;
        this.museoId = museoId;
    }
    
    // Métodos de validación
    public boolean validateRole(String authorizedRole) {
        return role != null && role.equals(authorizedRole);
    }
    
    public boolean validateAction(String eraseMuseumAction) {
        return action != null && action.equals(eraseMuseumAction);
    }
    
    // Getters y Setters
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getAction() {
        return action;
    }
    
    public void setAction(String action) {
        this.action = action;
    }
    
    public int getMuseoId() {
        return museoId;
    }
    
    public void setMuseoId(int museoId) {
        this.museoId = museoId;
    }
}
