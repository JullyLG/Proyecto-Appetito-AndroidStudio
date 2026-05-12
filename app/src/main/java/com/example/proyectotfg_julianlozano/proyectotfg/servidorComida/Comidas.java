package com.example.proyectotfg_julianlozano.proyectotfg.servidorComida;

import java.io.Serializable;

public class Comidas implements Serializable {

    private int IdCateg;
    private String Descripcion;
    private boolean MejoresValorados;
    private int Id;
    private String Imagen;
    private int LocalizacionId;
    private double Precio;
    private int PrecioId;
    private double Puntuacion;
    private int TiempoId;
    private int TiempoDur;
    private String Titulo;
    private int NumeroDeProd;

    public Comidas() {
    }

    @Override
    public String toString() {
        return Titulo ;
    }

    public int getNumeroDeProd() {
        return NumeroDeProd;
    }

    public void setNumeroDeProd(int numeroDeProd) {
        NumeroDeProd = numeroDeProd;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public int getTiempoDur() {
        return TiempoDur;
    }

    public void setTiempoDur(int tiempoDur) {
        TiempoDur = tiempoDur;
    }

    public int getTiempoId() {
        return TiempoId;
    }

    public void setTiempoId(int tiempoId) {
        TiempoId = tiempoId;
    }

    public double getPuntuacion() {
        return Puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        Puntuacion = puntuacion;
    }

    public int getPrecioId() {
        return PrecioId;
    }

    public void setPrecioId(int precioId) {
        PrecioId = precioId;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    public String getImagen() {
        return Imagen;
    }

    public void setImagen(String imagen) {
        Imagen = imagen;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public boolean isMejoresValorados() {
        return MejoresValorados;
    }

    public void setMejoresValorados(boolean mejoresValorados) {
        MejoresValorados = mejoresValorados;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public int getIdCateg() {
        return IdCateg;
    }

    public void setIdCateg(int idCateg) {
        IdCateg = idCateg;
    }
}
