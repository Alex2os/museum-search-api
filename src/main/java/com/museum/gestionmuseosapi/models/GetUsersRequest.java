package com.museum.gestionmuseosapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Modelo de solicitud para obtener usuarios
 * Incluye validación de rol y acción
 */
public class GetUsersRequest {
    
    @JsonProperty("role")
    private String role;
    
    @JsonProperty("action")
    private String action;
    
    // Constructor sin parámetros (requerido para ASP.NET binding automático)
    public GetUsersRequest() {
    }
    
    public GetUsersRequest(String role, String action) {
        this.role = role;
        this.action = action;
    }
    
    // Métodos de validación
    public boolean validateRole(String authorizedRole) {
        return role != null && role.equals(authorizedRole);
    }
    
    public boolean validateAction(String getUsersAction) {
        return action != null && action.equals(getUsersAction);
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
}
