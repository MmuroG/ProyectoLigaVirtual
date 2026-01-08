package com.example.proyecto_liga_virtual.modelo;

public class Partido {
    int idPartido;
    String local;
    String visitante;
    //DatosEquipos local;
    //DatosEquipos visitante;
    int goles_local;
    int goles_visitante;
    int jornada;

//    public Partido(DatosEquipos local, DatosEquipos visitante) {
//        this.local = local;
//        this.visitante = visitante;
//    }
//
//    public Partido(DatosEquipos local, DatosEquipos visitante, int goles_local, int goles_visitante) {
//        this.local = local;
//        this.visitante = visitante;
//        this.goles_local = goles_local;
//        this.goles_visitante = goles_visitante;
//    }


    public Partido(int idPartido, String local, String visitante, int goles_local, int goles_visitante) {
        this.idPartido = idPartido;
        this.local = local;
        this.visitante = visitante;
        this.goles_local = goles_local;
        this.goles_visitante = goles_visitante;
    }

    public Partido(String local, String visitante, int goles_local, int goles_visitante) {
        this.local = local;
        this.visitante = visitante;
        this.goles_local = goles_local;
        this.goles_visitante = goles_visitante;
    }

    public Partido() {

    }

//    public DatosEquipos getLocal() {
//        return local;
//    }
//
//    public void setLocal(DatosEquipos local) {
//        this.local = local;
//    }
//
//    public DatosEquipos getVisitante() {
//        return visitante;
//    }
//
//    public void setVisitante(DatosEquipos visitante) {
//        this.visitante = visitante;
//    }


    public int getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(int idPartido) {
        this.idPartido = idPartido;
    }

    public int getJornada() {
        return jornada;
    }

    public void setJornada(int jornada) {
        this.jornada = jornada;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getVisitante() {
        return visitante;
    }

    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }

    public int getGoles_local() {
        return goles_local;
    }

    public void setGoles_local(int goles_local) {
        this.goles_local = goles_local;
    }

    public int getGoles_visitante() {
        return goles_visitante;
    }

    public void setGoles_visitante(int goles_visitante) {
        this.goles_visitante = goles_visitante;
    }
}
