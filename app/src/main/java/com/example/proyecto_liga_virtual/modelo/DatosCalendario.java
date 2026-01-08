package com.example.proyecto_liga_virtual.modelo;

import java.util.ArrayList;
import java.util.List;

public class DatosCalendario {
    int codigo;
    List<Partido> partidos = new ArrayList<>();
    int jornada;
    int id_liga;

    public DatosCalendario(int codigo, List<Partido> partidos, int jornada, int id_liga) {
        this.codigo = codigo;
        this.partidos = partidos;
        this.jornada = jornada;
        this.id_liga = id_liga;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public List<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(List<Partido> partidos) {
        this.partidos = partidos;
    }

    public int getJornada() {
        return jornada;
    }

    public void setJornada(int jornada) {
        this.jornada = jornada;
    }

    public int getId_liga() {
        return id_liga;
    }

    public void setId_liga(int id_liga) {
        this.id_liga = id_liga;
    }
}
