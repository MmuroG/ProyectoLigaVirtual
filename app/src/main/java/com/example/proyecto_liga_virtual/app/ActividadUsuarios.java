package com.example.proyecto_liga_virtual.app;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;
import com.example.proyecto_liga_virtual.modelo.DatosUsuarios;

import java.util.ArrayList;

public class ActividadUsuarios extends AppCompatActivity implements View.OnClickListener {

    ActivityResultLauncher<Intent> lanzadorAlta ;
    BDHelper usbdh;
    SQLiteDatabase dbw,dbr;
    RecyclerView vistaRecycler;
    ArrayList<DatosUsuarios> lista = new ArrayList<DatosUsuarios>();
    Adaptador adaptador;

    int posicionEdicion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_usuarios);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        dbw=usbdh.getWritableDatabase();
        dbr=usbdh.getReadableDatabase();

        lanzadorAlta=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult resultado) {

                        if(resultado.getResultCode()==RESULT_OK) {



                            String nombre = resultado.getData().getStringExtra("NOMBRE");
                            String apellido1 = resultado.getData().getStringExtra("APELLIDO1");
                            String apellido2 = resultado.getData().getStringExtra("APELLIDO2");
                            String email = resultado.getData().getStringExtra("EMAIL");


                            if (posicionEdicion == -999) {
                                dbw = usbdh.getWritableDatabase();
                                ContentValues cv = new ContentValues();

                                cv.put("nombre", nombre);
                                cv.put("ape_1", apellido1);
                                cv.put("ape_2", apellido2);
                                cv.put("email", email);
                                dbw.insert("Usuarios", null, cv);
                                //lista.add(new DatosLibros(titulo,autor,valoracion,prestado,notas,idioma,formato,fechaInicio,fechaFinal));
                                lista.clear();
                                dbr = usbdh.getReadableDatabase();
                                //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);
                                String[] campos = new String[]{"user_id", "nombre", "ape_1", "ape_2", "email"};
                                Cursor c = dbr.query("Usuarios", campos, null, null, null, null, "nombre");
                                if (c.moveToFirst()) {
                                    //Recorremos el cursor hasta que no haya más registros
                                    do {
                                        int id = c.getInt(0);
                                        nombre = c.getString(1);
                                        apellido1 = c.getString(2);
                                        apellido2 = c.getString(3);
                                        email = c.getString(4);


                                        //lista.add(new DatosLibros(titulo,autor,valoracion,prestado_a,notas,idioma,formato,fecha_ini,fecha_fin));
                                        lista.add(new DatosUsuarios(id, nombre, apellido1, apellido2, email));

                                    } while (c.moveToNext());

                                }
                                adaptador.notifyDataSetChanged();
                            } else {
                                int user_id = lista.get(posicionEdicion).getCodigo();
                                Log.d("CONSULTAR", "id: " + user_id);
                                dbw = usbdh.getWritableDatabase();
                                ContentValues cv = new ContentValues();
                                cv.put("nombre", nombre);
                                cv.put("ape_1", apellido1);
                                cv.put("ape_2", apellido2);
                                cv.put("email", email);

                                dbw.update("Usuarios", cv, "user_id=?", new String[]{String.valueOf(user_id)});
                                //lista.set(posicionEdicion,new DatosLibros(titulo,autor,valoracion,prestado,notas,idioma,formato,fechaInicio,fechaFinal));
                                lista.clear();
                                dbr = usbdh.getReadableDatabase();
                                //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);

                                String[] campos = new String[]{"user_id", "nombre", "ape_1", "ape_2", "email"};
                                Cursor c = dbr.query("Usuarios", campos, null, null, null, null, "nombre");
                                if (c.moveToFirst()) {
                                    //Recorremos el cursor hasta que no haya más registros
                                    do {
                                        int id = c.getInt(0);
                                        nombre = c.getString(1);
                                        apellido1 = c.getString(2);
                                        apellido2 = c.getString(3);
                                        email = c.getString(4);


                                        //lista.add(new DatosLibros(titulo,autor,valoracion,prestado_a,notas,idioma,formato,fecha_ini,fecha_fin));
                                        lista.add(new DatosUsuarios(id, nombre, apellido1, apellido2, email));

                                    } while (c.moveToNext());

                                }
                                c.close();
                            }
                            adaptador.notifyDataSetChanged();
                        }else {
                            Toast.makeText(ActividadUsuarios.this, "No ha hecho nada", Toast.LENGTH_SHORT).show();

                        }
                    }
                });

        dbr=usbdh.getReadableDatabase();
        //Cursor c = dbr.rawQuery(" SELECT codigo,nombre FROM Usuarios",null);
        String[] campos=new String[]{"user_id","nombre","ape_1","ape_2","email"};
        Cursor c=dbr.query("Usuarios",campos,null,null,null,null,"nombre");
        if (c.moveToFirst()) {
            //Recorremos el cursor hasta que no haya más registros
            do {
                int id=c.getInt(0);
                String nombre = c.getString(1);
                String apellido1 = c.getString(2);
                String apellido2 = c.getString(3);
                String email=c.getString(4);


                //lista.add(new DatosLibros(titulo,autor,valoracion,prestado_a,notas,idioma,formato,fecha_ini,fecha_fin));
                lista.add(new DatosUsuarios(id,nombre,apellido1,apellido2,email));

            } while(c.moveToNext());

        }
        c.close();

        vistaRecycler=findViewById(R.id.recyclerView);
        adaptador=new Adaptador(this,lista, this);

        vistaRecycler.setLayoutManager(new LinearLayoutManager(this));
        vistaRecycler.setAdapter(adaptador);

    }

    public void clickCrearUsuario(View view){
        lanzadorAlta.launch(new Intent(this, ActividadAltaUsuarios.class));
            posicionEdicion=-999;
    }

    @Override
    public void onClick(View v) {

        dbr=usbdh.getReadableDatabase();
        Intent i=new Intent(this, ActividadEditarUsuarios.class);

        posicionEdicion=vistaRecycler.getChildAdapterPosition(v);
        String nombre = lista.get(vistaRecycler.getChildAdapterPosition(v)).getNombre(); // Obtener el nombre
        Log.d("SQL", "Consultando por nombre: " + nombre);

        String[] campos=new String[]{"user_id","nombre","ape_1","ape_2","email"};
        Cursor c=dbr.query("Usuarios",campos,null,null,null,null,"nombre");

        if (c.moveToFirst()) {
            i.putExtra("NOMBRE", c.getString(1));
            i.putExtra("APELLIDO1", c.getString(2));
            i.putExtra("APELLIDO2", c.getString(3));
            i.putExtra("EMAIL", c.getString(4));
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
                String nombreAEliminar = lista.get(item.getGroupId()).getNombre();
                Log.d("BORRAR", "Titulo a eliminar: '" + nombreAEliminar + "'");

                // Eliminar de la base de datos con WHERE seguro
                int filasAfectadas = dbw.delete("Usuarios", "nombre=?", new String[]{nombreAEliminar});
                Log.d("BORRAR", "Filas afectadas: " + filasAfectadas);
                lista.remove(item.getGroupId());
                adaptador.notifyDataSetChanged();
                Toast.makeText(ActividadUsuarios.this, "Se ha eliminado el usuario", Toast.LENGTH_SHORT).show();

                return true;

            default:
                return super.onContextItemSelected(item);
        }

    }
}