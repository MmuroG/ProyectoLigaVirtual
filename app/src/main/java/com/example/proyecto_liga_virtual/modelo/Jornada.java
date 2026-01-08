package com.example.proyecto_liga_virtual.modelo;

import java.util.ArrayList;
import java.util.List;

public class Jornada {

    int numero;
    List<Partido> partidos = new ArrayList<>();

    public Jornada() {

    }

    public Jornada(int numero, List<Partido> partidos) {
        this.numero = numero;
        this.partidos = partidos;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(List<Partido> partidos) {
        this.partidos = partidos;
    }
}
