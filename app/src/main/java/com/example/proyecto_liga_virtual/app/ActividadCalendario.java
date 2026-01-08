package com.example.proyecto_liga_virtual.app;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.Jornada;
import com.example.proyecto_liga_virtual.modelo.Partido;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActividadCalendario extends AppCompatActivity implements View.OnClickListener{

    ActivityResultLauncher<Intent> lanzadorAlta ;
    BDHelper usbdh;
    SQLiteDatabase dbw,dbr;
    RecyclerView vistaRecycler;
    ArrayList<Partido> lista = new ArrayList<Partido>();
    AdaptadorCalendario adaptador;
    TextView tvJornada;
    int jornada=1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_calendario);

        Executor executor = Executors.newSingleThreadExecutor();


        usbdh=new BDHelper(this,"DBLiga", null,1);

        tvJornada=findViewById(R.id.tvJornada);


        Intent i = getIntent();

//        int jornada = i.getIntExtra("JORNADA",1);
//        String local = i.getStringExtra("LOCAL");
//        String visitante = i.getStringExtra("VISITANTE");
//        int goles_local = i.getIntExtra("GOLES_LOCAL",0);
//        int goles_visitante = i.getIntExtra("GOLES_VISITANTE",0);
//        String fechaPartido = i.getStringExtra("FECHA_INICIO");
//
//        tvJornada.setText(jornada);
//        spinner.setSelection(adaptador.getPosition(String.valueOf(user_id)));
//        tvFechaSeleccionada.setText(fecha_creacion);

        vistaRecycler=findViewById(R.id.recyclerViewCalendario);
        adaptador=new AdaptadorCalendario(this,lista, this);

        vistaRecycler.setLayoutManager(new LinearLayoutManager(this));
        vistaRecycler.setAdapter(adaptador);

        dbr=usbdh.getReadableDatabase();

        //executor.execute(() -> {


            int jornada=1;
            //int finalJornada = jornada;
            //runOnUiThread(() -> {
                tvJornada.setText(jornada+"");
//            });


//            String[] campos = new String[]{"jornada", "equipo_local", "equipo_visitante", "goles_local", "goles_visitante", "fecha_partido"};
//            Cursor c = dbr.query("Calendario", campos, null, null, null, null, null);
            Cursor c=dbr.rawQuery(
                    "SELECT * FROM Calendario WHERE jornada = ? ",
                    new String[]{"1"}
            );

            if (c.moveToFirst()) {
                do {
                    int id_partido= c.getInt(0);
                    jornada = c.getInt(1);
                    String local = c.getString(2);
                    String visitante = c.getString(3);
                    int goles_local = c.getInt(4);
                    int goles_visitante = c.getInt(5);
                    String fechaPartido = c.getString(6);

                    lista.add(new Partido(local, visitante, goles_local, goles_visitante));
                } while (c.moveToNext());
            }


            c.close();
            dbr.close();
        //});
    }

    public void clickAnterior(View view){
        dbr=usbdh.getReadableDatabase();

        //executor.execute(() -> {


        //int jornada= Integer.parseInt((String.valueOf((tvJornada.getText()))));
        //int finalJornada = jornada;
        jornada=jornada-1;
        tvJornada.setText((jornada+""));

        jornada=Integer.parseInt((String.valueOf((tvJornada.getText()))));

//            String[] campos = new String[]{"jornada", "equipo_local", "equipo_visitante", "goles_local", "goles_visitante", "fecha_partido"};
//            Cursor c = dbr.query("Calendario", campos, null, null, null, null, null);
        lista.clear();
        Cursor c=dbr.rawQuery(
                "SELECT * FROM Calendario WHERE jornada = ? ",
                new String[]{String.valueOf((jornada))}
        );

        if (c.moveToFirst()) {
            do {
                int id_partido= c.getInt(0);
                jornada = c.getInt(1);
                String local = c.getString(2);
                String visitante = c.getString(3);
                int goles_local = c.getInt(4);
                int goles_visitante = c.getInt(5);
                String fechaPartido = c.getString(6);

                lista.add(new Partido(local, visitante, goles_local, goles_visitante));
            } while (c.moveToNext());
        }


        c.close();
        dbr.close();
        adaptador.notifyDataSetChanged();
    }

    public void clickSiguiente(View view){
        dbr=usbdh.getReadableDatabase();

        //executor.execute(() -> {


        //int jornada= Integer.parseInt((String.valueOf((tvJornada.getText()))));
        //int finalJornada = jornada;
        jornada=jornada+1;
        tvJornada.setText((jornada+""));

        jornada=Integer.parseInt((String.valueOf((tvJornada.getText()))));

//            String[] campos = new String[]{"jornada", "equipo_local", "equipo_visitante", "goles_local", "goles_visitante", "fecha_partido"};
//            Cursor c = dbr.query("Calendario", campos, null, null, null, null, null);
        lista.clear();
        Cursor c=dbr.rawQuery(
                "SELECT * FROM Calendario WHERE jornada = ? ",
                new String[]{String.valueOf((jornada))}
        );

        if (c.moveToFirst()) {
            do {
                int id_partido= c.getInt(0);
                jornada = c.getInt(1);
                String local = c.getString(2);
                String visitante = c.getString(3);
                int goles_local = c.getInt(4);
                int goles_visitante = c.getInt(5);
                String fechaPartido = c.getString(6);

                lista.add(new Partido(local, visitante, goles_local, goles_visitante));
            } while (c.moveToNext());
        }


        c.close();
        dbr.close();
        adaptador.notifyDataSetChanged();
    }

    public void clickSimular(View view){
//        for (Partido p : lista) {
//            p.setGoles_local(generarGoles(true));
//            p.setGoles_visitante(generarGoles(false));
//
//            // aquí luego guardarías en la BD
//            dbw = usbdh.getWritableDatabase();
//            ContentValues cv = new ContentValues();
//
//            cv.put("goles_local", p.getGoles_local());
//            cv.put("goles_visitante", p.getGoles_visitante());
//
//            dbw.update("Calendario",  cv,"id_partido=?",new String[]{String.valueOf(p.getIdPartido())});
//        }
        dbr = usbdh.getReadableDatabase();
        Cursor c2=dbr.rawQuery(
                "SELECT * FROM Calendario WHERE jornada = ? ",
                new String[]{String.valueOf((jornada))}
        );

        if (c2.moveToFirst()) {
            do {
                int id_partido= c2.getInt(0);
                jornada = c2.getInt(1);
                String local = c2.getString(2);
                String visitante = c2.getString(3);
                int goles_local = c2.getInt(4);
                int goles_visitante = c2.getInt(5);
                String fechaPartido = c2.getString(6);

                lista.add(new Partido(local, visitante, goles_local, goles_visitante));

                goles_local=generarGoles(true);
                goles_visitante=generarGoles(false);

                // aquí luego guardarías en la BD
                dbw = usbdh.getWritableDatabase();
                ContentValues cv = new ContentValues();

                cv.put("goles_local", goles_local);
                cv.put("goles_visitante", goles_visitante);

                dbw.update("Calendario",  cv,"id_partido=?",new String[]{String.valueOf(id_partido)});
            } while (c2.moveToNext());
        }
        lista.clear();
        //dbr = usbdh.getReadableDatabase();
        //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);

//        String[] campos = new String[]{"jornada", "equipo_local", "equipo_visitante", "goles_local","goles_visitante","fecha_partido"};
//        Cursor c = dbr.query("Calendario", campos, null, null, null, null, null);
        Cursor c=dbr.rawQuery(
                "SELECT * FROM Calendario WHERE jornada = ? ",
                new String[]{(String) tvJornada.getText()}
        );
        if (c.moveToFirst()) {
            //Recorremos el cursor hasta que no haya más registros
            do {
                String equipo_local = c.getString(2);
                String equipo_visitante = c.getString(3);
                int goles_local = c.getInt(4);
                int goles_visitante = c.getInt(5);

                lista.add(new Partido(equipo_local, equipo_visitante, goles_local, goles_visitante));

                if(goles_local>goles_visitante){
                    dbw.execSQL(
                            "UPDATE CLASIFICACION SET puntos = puntos + ? WHERE nombre_equipo = ?",
                            new Object[]{ 3, equipo_local }
                    );
                } else if (goles_local==goles_visitante) {
                    dbw.execSQL(
                            "UPDATE CLASIFICACION SET puntos = puntos + ? WHERE nombre_equipo = ?",
                            new Object[]{ 1, equipo_local }
                    );
                    dbw.execSQL(
                            "UPDATE CLASIFICACION SET puntos = puntos + ? WHERE nombre_equipo = ?",
                            new Object[]{ 1, equipo_visitante }
                    );
                }else{
                    dbw.execSQL(
                            "UPDATE CLASIFICACION SET puntos = puntos + ? WHERE nombre_equipo = ?",
                            new Object[]{ 3, equipo_visitante }
                    );
                }
                dbw.execSQL(
                        "UPDATE CLASIFICACION SET " +
                                "goles_favor = goles_favor + ?, " +
                                "goles_contra = goles_contra + ?, " +
                                "diferencia_goles = diferencia_goles + ? " +
                                "WHERE nombre_equipo = ?",
                        new Object[]{ goles_local, goles_visitante, goles_local - goles_visitante, equipo_local }
                );
                dbw.execSQL(
                        "UPDATE CLASIFICACION SET " +
                                "goles_favor = goles_favor + ?, " +
                                "goles_contra = goles_contra + ?, " +
                                "diferencia_goles = diferencia_goles + ? " +
                                "WHERE nombre_equipo = ?",
                        new Object[]{ goles_visitante, goles_local, goles_visitante - goles_local, equipo_visitante }
                );


            } while (c.moveToNext());

        }
        dbr.close();
        dbw.close();
        c.close();
        adaptador.notifyDataSetChanged();

        Toast.makeText(ActividadCalendario.this, "Jornada simulada", Toast.LENGTH_SHORT).show();
    }

    private int generarGoles(boolean esLocal) {
        Random random = new Random();
        int r = random.nextInt(100); // 0-99

        // Ventaja local
        if (esLocal) {
            r += 5; // más probabilidad de marcar
            if (r > 99) r = 99;
        }

        if (r <= 20) return 0;
        if (r <= 45) return 1;
        if (r <= 70) return 2;
        if (r <= 85) return 3;
        if (r <= 94) return 4;
        return 5;
    }

    @Override
    public void onClick(View v) {

    }
}