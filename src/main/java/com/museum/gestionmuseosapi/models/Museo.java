package com.museum.gestionmuseosapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Modelo para representar un museo
 * Este modelo contiene toda la información de un museo
 */
public class Museo {
    
    @JsonProperty("museo_id")
    private int museoId;
    
    @JsonProperty("nombre")
    private String nombre;
    
    @JsonProperty("direccion")
    private String direccion;
    
    @JsonProperty("codigo_postal")
    private String codigoPostal;
    
    @JsonProperty("telefono")
    private String telefono;
    
    @JsonProperty("horario")
    private String horario;
    
    @JsonProperty("tipo_museo")
    private String tipoMuseo;
    
    @JsonProperty("municipio")
    private String municipio;
    
    // Constructor sin parámetros (requerido para Jackson)
    public Museo() {
    }
    
    // Constructor con todos los parámetros
    public Museo(int museoId, String nombre, String direccion, String codigoPostal, 
                 String telefono, String horario, String tipoMuseo, String municipio) {
        this.museoId = museoId;
        this.nombre = nombre;
        this.direccion = direccion;
        this.codigoPostal = codigoPostal;
        this.telefono = telefono;
        this.horario = horario;
        this.tipoMuseo = tipoMuseo;
        this.municipio = municipio;
    }
    
    // Getters y Setters
    public int getMuseoId() {
        return museoId;
    }
    
    public void setMuseoId(int museoId) {
        this.museoId = museoId;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getCodigoPostal() {
        return codigoPostal;
    }
    
    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getHorario() {
        return horario;
    }
    
    public void setHorario(String horario) {
        this.horario = horario;
    }
    
    public String getTipoMuseo() {
        return tipoMuseo;
    }
    
    public void setTipoMuseo(String tipoMuseo) {
        this.tipoMuseo = tipoMuseo;
    }
    
    public String getMunicipio() {
        return municipio;
    }
    
    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }
}
