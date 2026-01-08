package com.example.proyecto_liga_virtual.modelo;

public class DatosEquipos {

    int id_equip;
    int id_user;
    String nombre_equip;
    String fecha_creacion;



    public DatosEquipos(int id_equip, int id_user, String nombre_equip, String fecha_creacion) {
        this.id_equip = id_equip;
        this.id_user = id_user;
        this.nombre_equip = nombre_equip;
        this.fecha_creacion = fecha_creacion;
    }

    public DatosEquipos(int id_equip, String nombre_equip) {
        this.id_equip = id_equip;
        this.nombre_equip = nombre_equip;
    }

    public int getId_equip() {
        return id_equip;
    }

    public void setId_equip(int id_equip) {
        this.id_equip = id_equip;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public String getNombre_equip() {
        return nombre_equip;
    }

    public void setNombre_equip(String nombre_equip) {
        this.nombre_equip = nombre_equip;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }


    @Override
    public String toString() {
        return  nombre_equip;
    }
}
