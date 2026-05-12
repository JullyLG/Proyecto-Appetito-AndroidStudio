package com.example.proyectotfg_julianlozano.proyectotfg.servidorComida;

public class Precio {

    private int Id;
    private String Rango;

    public Precio() {
    }

    @Override
    public String toString() {
        return  Rango;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getRango() {
        return Rango;
    }

    public void setRango(String rango) {
        Rango = rango;
    }
}
