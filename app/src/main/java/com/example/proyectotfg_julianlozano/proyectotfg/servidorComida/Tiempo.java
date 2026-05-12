package com.example.proyectotfg_julianlozano.proyectotfg.servidorComida;

public class Tiempo {

    private int Id;
    private String Duracion;

    public Tiempo() {
    }

    @Override
    public String toString() {
        return  Duracion;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getDuracion() {
        return Duracion;
    }

    public void setDuracion(String duracion) {
        Duracion = duracion;
    }
}
