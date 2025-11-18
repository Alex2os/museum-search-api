package com.museum.gestionmuseosapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Modelo de solicitud para login de usuario
 * Se recibe desde el cliente con el username y password
 */
public class LoginRequest {
    
    @JsonProperty("username")
    private String username;
    
    @JsonProperty("password")
    private String password;
    
    // Constructor sin parámetros (requerido para deserialización JSON)
    public LoginRequest() {
    }
    
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters y Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
