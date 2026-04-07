package com.example.artistas.model;

public class Artista {
    private Long id;
    private String nombre;
    private String apellido;
    private String generoArtistico;
    private CostoFunciones costoFunciones;

    public Artista(){}

    public Artista(Long id, String nombre, String apellido, String generoArtistico) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.generoArtistico = generoArtistico;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGeneroArtistico() {
        return generoArtistico;
    }

    public void setGeneroArtistico(String generoArtistico) {
        this.generoArtistico = generoArtistico;
    }

    public CostoFunciones getCostoFunciones() {
        return costoFunciones;
    }

    public void setCostoFunciones(CostoFunciones costoFunciones) {
        this.costoFunciones = costoFunciones;
    }

    
}
