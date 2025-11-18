package com.museum.gestionmuseosapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Modelo para representar un usuario
 */
public class Usuario {
    
    @JsonProperty("usuario_id")
    private int usuarioId;
    
    @JsonProperty("nombre_usuario")
    private String nombreUsuario;
    
    @JsonProperty("correo")
    private String correo;
    
    // Constructor sin parámetros
    public Usuario() {
    }
    
    // Constructor con todos los parámetros
    public Usuario(int usuarioId, String nombreUsuario, String correo) {
        this.usuarioId = usuarioId;
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
    }
    
    // Getters y Setters
    public int getUsuarioId() {
        return usuarioId;
    }
    
    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }
    
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    
    public String getCorreo() {
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
