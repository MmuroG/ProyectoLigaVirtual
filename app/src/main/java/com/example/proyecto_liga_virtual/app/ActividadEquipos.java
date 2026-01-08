package com.example.proyecto_liga_virtual.app;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosEquipos;
import com.example.proyecto_liga_virtual.modelo.DatosUsuarios;

import java.util.ArrayList;

public class ActividadEquipos extends AppCompatActivity implements View.OnClickListener{

    ActivityResultLauncher<Intent> lanzadorAlta ;
    BDHelper usbdh;
    SQLiteDatabase dbw,dbr;
    RecyclerView vistaRecycler;
    ArrayList<DatosEquipos> lista = new ArrayList<DatosEquipos>();
    AdaptadorEquipos adaptador;

    int posicionEdicion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_equipos);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        dbw=usbdh.getWritableDatabase();
        dbr=usbdh.getReadableDatabase();

        lanzadorAlta=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult resultado) {

                        if(resultado.getResultCode()==RESULT_OK) {



                            String nombre = resultado.getData().getStringExtra("NOMBRE");
                            int userId = resultado.getData().getIntExtra("USER_ID",0);
                            String fechaCreacion = resultado.getData().getStringExtra("FECHA_CREACION");



                            if (posicionEdicion == -999) {
                                dbw = usbdh.getWritableDatabase();
                                ContentValues cv = new ContentValues();

                                cv.put("nombre", nombre);
                                cv.put("USER_ID", userId);
                                cv.put("FECHA_CREACION", fechaCreacion);
                                dbw.insert("Equipos", null, cv);
                                //lista.add(new DatosLibros(titulo,autor,valoracion,prestado,notas,idioma,formato,fechaInicio,fechaFinal));
                                lista.clear();
                                dbr = usbdh.getReadableDatabase();
                                //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);
                                String[] campos = new String[]{"equip_id", "nombre", "user_id", "fecha_creacion"};
                                Cursor c = dbr.query("Equipos", campos, null, null, null, null, "nombre");
                                if (c.moveToFirst()) {
                                    //Recorremos el cursor hasta que no haya más registros
                                    do {
                                        int id = c.getInt(0);
                                        nombre = c.getString(1);
                                        userId = c.getInt(2);
                                        fechaCreacion = c.getString(3);


                                        lista.add(new DatosEquipos(id, userId, nombre, fechaCreacion));

                                    } while (c.moveToNext());

                                }
                                adaptador.notifyDataSetChanged();
                            } else {
                                int equip_id = lista.get(posicionEdicion).getId_equip();
                                Log.d("CONSULTAR", "id: " + equip_id);
                                dbw = usbdh.getWritableDatabase();
                                ContentValues cv = new ContentValues();
                                cv.put("nombre", nombre);
                                cv.put("USER_ID", userId);
                                cv.put("FECHA_CREACION", fechaCreacion);

                                dbw.update("Equipos", cv, "equip_id=?", new String[]{String.valueOf(equip_id)});
                                //lista.set(posicionEdicion,new DatosLibros(titulo,autor,valoracion,prestado,notas,idioma,formato,fechaInicio,fechaFinal));
                                lista.clear();
                                dbr = usbdh.getReadableDatabase();
                                //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);

                                String[] campos = new String[]{"equip_id", "nombre", "user_id", "fecha_creacion"};
                                Cursor c = dbr.query("Equipos", campos, null, null, null, null, "nombre");
                                if (c.moveToFirst()) {
                                    //Recorremos el cursor hasta que no haya más registros
                                    do {
                                        int id = c.getInt(0);
                                        nombre = c.getString(1);
                                        userId = c.getInt(2);
                                        fechaCreacion = c.getString(3);


                                        lista.add(new DatosEquipos(id, userId, nombre, fechaCreacion));

                                    } while (c.moveToNext());

                                }
                                c.close();
                            }
                            adaptador.notifyDataSetChanged();
                        }else {
                            Toast.makeText(ActividadEquipos.this, "No ha hecho nada", Toast.LENGTH_SHORT).show();

                        }
                    }
                });

        dbr=usbdh.getReadableDatabase();
        //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);
        String[] campos = new String[]{"equip_id", "nombre", "user_id", "fecha_creacion"};
        Cursor c = dbr.query("Equipos", campos, null, null, null, null, "nombre");
        if (c.moveToFirst()) {
            //Recorremos el cursor hasta que no haya más registros
            do {
                int id = c.getInt(0);
                String nombre = c.getString(1);
                int userId = c.getInt(2);
                String fechaCreacion = c.getString(3);


                lista.add(new DatosEquipos(id, userId, nombre, fechaCreacion));

            } while(c.moveToNext());

        }
        c.close();

        vistaRecycler=findViewById(R.id.recyclerViewEquipos);
        adaptador=new AdaptadorEquipos(this,lista, this);

        vistaRecycler.setLayoutManager(new LinearLayoutManager(this));
        vistaRecycler.setAdapter(adaptador);
    }

    public void clickCrearEquipo(View view){
        lanzadorAlta.launch(new Intent(this, ActividadAltaEquipos.class));
        posicionEdicion=-999;
    }

    @Override
    public void onClick(View v) {
        dbr=usbdh.getReadableDatabase();
        Intent i=new Intent(this, ActividadEditarEquipos.class);

        posicionEdicion=vistaRecycler.getChildAdapterPosition(v);
        String nombre = lista.get(vistaRecycler.getChildAdapterPosition(v)).getNombre_equip(); // Obtener el nombre dinámicamente
        Log.d("SQL", "Consultando por nombre: " + nombre);

        String[] campos=new String[]{"equip_id","nombre","user_id","fecha_creacion"};
        Cursor c=dbr.query("Equipos",campos,null,null,null,null,"nombre");

        if (c.moveToFirst()) {
            i.putExtra("NOMBRE", c.getString(1));
            i.putExtra("USER_ID", c.getString(2));
            i.putExtra("FECHA_CREACION", c.getString(3));
        }
        c.close();

        lanzadorAlta.launch(i);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case 121:


            case 122:
                //tv.setText("Borrar");
                dbw=usbdh.getWritableDatabase();
                //dbw.execSQL(sqlEliminar);
                String nombreAEliminar = lista.get(item.getGroupId()).getNombre_equip();
                Log.d("BORRAR", "Nombre a eliminar: '" + nombreAEliminar + "'");

                // Eliminar de la base de datos con WHERE seguro
                int filasAfectadas = dbw.delete("Equipos", "nombre=?", new String[]{nombreAEliminar});
                Log.d("BORRAR", "Filas afectadas: " + filasAfectadas);
                lista.remove(item.getGroupId());
                adaptador.notifyDataSetChanged();
                Toast.makeText(ActividadEquipos.this, "Se ha eliminado el equipo", Toast.LENGTH_SHORT).show();
                return true;

            default:
                return super.onContextItemSelected(item);
        }

    }
}