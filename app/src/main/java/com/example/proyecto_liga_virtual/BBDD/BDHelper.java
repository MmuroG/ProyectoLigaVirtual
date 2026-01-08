package com.example.proyecto_liga_virtual.BBDD;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class BDHelper extends SQLiteOpenHelper {

    String sqlCreateUsuarios="CREATE TABLE Usuarios (user_id integer primary key autoincrement, \n" +
            "\t nombre text not null, ape_1 text not null, ape_2 text, email text not null);\n";

    String sqlCreateEquipos="CREATE TABLE Equipos (equip_id integer primary key autoincrement, \n" +
            "\t nombre text not null, user_id text not null, fecha_creacion long not null);\n";

    String sqlCreateClasificacion="CREATE TABLE Clasificacion (posicion integer, \n" +
            "\t nombre_equipo text not null, goles_favor integer not null, goles_contra integer not null," +
            " diferencia_goles integer not null,puntos integer not null);\n";

    String sqlCreateCalendario="CREATE TABLE Calendario (id_partido integer primary key autoincrement ,jornada integer not null, \n" +
            "\t equipo_local integer not null, equipo_visitante integer not null, goles_local integer,goles_visitante, fecha_partido long);\n";

    public BDHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(sqlCreateUsuarios);
        db.execSQL(sqlCreateEquipos);
        db.execSQL(sqlCreateClasificacion);
        db.execSQL(sqlCreateCalendario);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        db.execSQL("DROP TABLE IF EXISTS Usuarios");
        db.execSQL(sqlCreateUsuarios);
        db.execSQL("DROP TABLE IF EXISTS Equipos");
        db.execSQL(sqlCreateEquipos);
        db.execSQL("DROP TABLE IF EXISTS Clasificacion");
        db.execSQL(sqlCreateClasificacion);
        db.execSQL("DROP TABLE IF EXISTS Calendario");
        db.execSQL(sqlCreateCalendario);
    }

//    @Override
//    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
//        db.execSQL("DROP TABLE IF EXISTS Usuarios");
//        db.execSQL("DROP TABLE IF EXISTS Equipos");
//        db.execSQL("DROP TABLE IF EXISTS Clasificacion");
//        db.execSQL("DROP TABLE IF EXISTS Calendario");
//        onCreate(db);
//    }

    public ArrayList<String> obtenerUserId() {
        ArrayList<String> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT user_id FROM Usuarios",
                null
        );

        if (c.moveToFirst()) {
            do {
                lista.add(c.getString(0));
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return lista;
    }

}
