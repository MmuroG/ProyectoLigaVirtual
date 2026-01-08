package com.example.proyecto_liga_virtual.app;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosClasificacion;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.Partido;

import java.util.ArrayList;

public class ActividadClasificacion extends AppCompatActivity implements View.OnClickListener{

    BDHelper usbdh;
    SQLiteDatabase dbw,dbr;
    RecyclerView vistaRecycler;
    ArrayList<DatosClasificacion> lista = new ArrayList<DatosClasificacion>();
    AdaptadorClasificacion adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_clasificacion);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        dbr=usbdh.getReadableDatabase();
        //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);
        String[] campos = new String[]{"nombre_equipo", "goles_favor", "goles_contra","diferencia_goles", "puntos"};
        Cursor c = dbr.query("Clasificacion", campos, null, null, null, null, "puntos DESC, diferencia_goles DESC");
        if (c.moveToFirst()) {
            //Recorremos el cursor hasta que no haya más registros
            do {
                String equipo = c.getString(0);
                int goles_favor = c.getInt(1);
                int goles_contra = c.getInt(2);
                int diferencia_goles = c.getInt(3);
                int puntos = c.getInt(4);


                lista.add(new DatosClasificacion(equipo, goles_favor, goles_contra,diferencia_goles,puntos));

            } while(c.moveToNext());

        }
        c.close();

        vistaRecycler=findViewById(R.id.recyclerViewClasificacion);
        adaptador=new AdaptadorClasificacion(this,lista, this);

        vistaRecycler.setLayoutManager(new LinearLayoutManager(this));
        vistaRecycler.setAdapter(adaptador);
    }

    @Override
    public void onClick(View v) {

    }
}