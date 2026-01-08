package com.example.proyecto_liga_virtual.modelo;

public class DatosClasificacion {

    int posicion;
    String equipo;
    int goles_favor;
    int goles_contra;
    int diferencia_goles;
    int puntos;

    public DatosClasificacion(String equipo, int goles_favor, int goles_contra, int diferencia_goles, int puntos) {
        this.equipo = equipo;
        this.goles_favor = goles_favor;
        this.goles_contra = goles_contra;
        this.diferencia_goles = diferencia_goles;
        this.puntos = puntos;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public int getGoles_favor() {
        return goles_favor;
    }

    public void setGoles_favor(int goles_favor) {
        this.goles_favor = goles_favor;
    }

    public int getGoles_contra() {
        return goles_contra;
    }

    public void setGoles_contra(int goles_contra) {
        this.goles_contra = goles_contra;
    }

    public int getDiferencia_goles() {
        return diferencia_goles;
    }

    public void setDiferencia_goles(int diferencia_goles) {
        this.diferencia_goles = diferencia_goles;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
