package com.example.proyecto_liga_virtual.app;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.Jornada;
import com.example.proyecto_liga_virtual.modelo.Partido;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    ActivityResultLauncher<Intent> lanzadorAlta ;
    BDHelper usbdh;
    SQLiteDatabase dbr,dbw;
    ArrayList<DatosEquipos> listaEquipos = new ArrayList<DatosEquipos>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usbdh=new BDHelper(this,"DBLiga", null,1);



        lanzadorAlta=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult resultado) {

                    }
                });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    public void clickCrearLiga(View view){

        dbr=usbdh.getReadableDatabase();
        dbw=usbdh.getWritableDatabase();

        dbw.delete("CLASIFICACION", null, null);
        dbw.delete("CALENDARIO", null, null);

        Cursor c = dbr.rawQuery(" SELECT Count(*) FROM Equipos",null);
        int totalEquipos=0;
        if (c.moveToFirst()) {
            totalEquipos = c.getInt(0);
        }
        c.close();



        if (totalEquipos < 3) {
            Toast.makeText(this, "Necesitas al menos 3 equipos para crear una liga",
                    Toast.LENGTH_LONG).show();
            return;
        }else {
            Cursor c2 = dbr.rawQuery(
                    "SELECT equip_id, nombre FROM EQUIPOS ORDER BY equip_id",
                    null
            );

            if (c2.moveToFirst()) {
                do {
                    int id = c2.getInt(0);
                    String nombre = c2.getString(1);
                    listaEquipos.add(new DatosEquipos(id, nombre));

                    ContentValues values = new ContentValues();
                    values.put("nombre_equipo", nombre);
                    values.put("goles_favor", 0);
                    values.put("goles_contra", 0);
                    values.put("diferencia_goles", 0);
                    values.put("puntos", 0);
                    dbw.insert("CLASIFICACION", null, values);

                } while (c2.moveToNext());
            }
            Log.d("CONSULTAR", "EQUIPOS: " + listaEquipos);

            c2.close();
            dbr.close();
            dbw.close();
            generarIdaVuelta(listaEquipos);
            Toast.makeText(this, "La liga esta creada",
                    Toast.LENGTH_LONG).show();
        }

    }

    @NonNull
    public List<Jornada> generarIdaVuelta(List<DatosEquipos> equiposOriginales) {

        BDHelper usbdh;
        SQLiteDatabase dbr,dbw;
        usbdh=new BDHelper(this,"DBLiga", null,1);
        List<DatosEquipos> equipos = new ArrayList<>(equiposOriginales);

        // Equipo fantasma si impar
        boolean impar = equipos.size() % 2 != 0;
        if (impar) {
            equipos.add(null);
        }

        int n = equipos.size();
        int jornadasIda = n - 1;
        int partidosPorJornada = n / 2;

        List<Jornada> calendario = new ArrayList<>();

        // ---------- IDA ----------
        for (int j = 0; j < jornadasIda; j++) {

            Jornada jornada = new Jornada();
            jornada.setNumero(j + 1);

            for (int i = 0; i < partidosPorJornada; i++) {

                int localIndex = (j + i) % (n - 1);
                int visitanteIndex = (n - 1 - i + j) % (n - 1);

                if (i == 0) {
                    visitanteIndex = n - 1;
                }

                DatosEquipos local = equipos.get(localIndex);
                DatosEquipos visitante = equipos.get(visitanteIndex);

                if (local != null && visitante != null) {
                    Partido p = new Partido();
                    p.setLocal(String.valueOf(local));
                    p.setVisitante(String.valueOf(visitante));
                    jornada.getPartidos().add(p);
                    dbw = usbdh.getWritableDatabase();
                    ContentValues cv = new ContentValues();
                    cv.put("JORNADA", String.valueOf(j+1));
                    cv.put("EQUIPO_LOCAL", p.getLocal());
                    cv.put("EQUIPO_VISITANTE", p.getVisitante());
                    //cv.put("EQUIPO_LOCAL", String.valueOf(localIndex+1));
                    //cv.put("EQUIPO_VISITANTE", String.valueOf(visitanteIndex+1));
                    dbw.insert("CALENDARIO", null, cv);
                    dbw.close();
                }
            }

            calendario.add(jornada);
        }

        int offset = calendario.size();

        // ---------- VUELTA ----------
        for (int j = 0; j < jornadasIda; j++) {

            Jornada vuelta = new Jornada();
            vuelta.setNumero(offset + j + 1);

            Jornada ida = calendario.get(j);

            for (Partido p : ida.getPartidos()) {
                Partido invertido = new Partido();
                invertido.setLocal(p.getVisitante());
                invertido.setVisitante(p.getLocal());
                vuelta.getPartidos().add(invertido);
                dbw = usbdh.getWritableDatabase();
                ContentValues cv = new ContentValues();
                cv.put("JORNADA", String.valueOf(j+1+jornadasIda));
                cv.put("EQUIPO_LOCAL", invertido.getLocal());
                cv.put("EQUIPO_VISITANTE", invertido.getVisitante());
                dbw.insert("CALENDARIO", null, cv);
            }

            calendario.add(vuelta);
        }

        return calendario;
    }

    public void clickUsuarios(View view){
        lanzadorAlta.launch(new Intent(this, ActividadUsuarios.class));
    }
    public void clickEquipos(View view){
        lanzadorAlta.launch(new Intent(this, ActividadEquipos.class));
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_usuarios) {
            lanzadorAlta.launch(new Intent(this, ActividadUsuarios.class));
        }
        if (item.getItemId() == R.id.menu_equipos) {
            lanzadorAlta.launch(new Intent(this, ActividadEquipos.class));
        }
        if (item.getItemId() == R.id.menu_calendario) {
            dbr=usbdh.getReadableDatabase();
            Intent i=new Intent(this, ActividadCalendario.class);

            int jornada=1;
            String[] campos=new String[]{"equip_id","nombre","user_id","fecha_creacion"};
            Cursor c=dbr.query("Equipos",campos, String.valueOf(jornada),null,null,null,null);

            if (c.moveToFirst()) {
                i.putExtra("NOMBRE", c.getString(1));
                i.putExtra("USER_ID", c.getString(2));
                i.putExtra("FECHA_CREACION", c.getString(3));
            }
            c.close();

            lanzadorAlta.launch(i);


        }
        if (item.getItemId() == R.id.menu_clasificacion) {
            lanzadorAlta.launch(new Intent(this, ActividadClasificacion.class));
        }
        return true;
    }
}