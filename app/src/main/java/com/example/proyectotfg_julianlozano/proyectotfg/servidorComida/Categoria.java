package com.example.proyectotfg_julianlozano.proyectotfg.servidorComida;

import com.google.firebase.database.PropertyName;

public class Categoria {

    @PropertyName("Id")
    private int id;
    private String ImagenC;
    private String Nombre;

    public Categoria() {

    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    @PropertyName("Id")
    public int getId() {
        return id;
    }

    @PropertyName("Id")
    public void setId(int id) {
        this.id = id;
    }

    public String getImagenC() {
        return ImagenC;
    }

    public void setImagenC(String imagenC) {
        ImagenC = imagenC;
    }
}
