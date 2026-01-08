package com.example.proyecto_liga_virtual.app;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ActividadEditarEquipos extends AppCompatActivity {

    EditText etNombreEditar;
    TextView tvFechaSeleccionada;
    Spinner spinner;
    BDHelper usbdh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_editar_equipos);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        etNombreEditar=findViewById(R.id.etNombreEdicion);
        spinner=findViewById(R.id.spinner2);
        tvFechaSeleccionada=findViewById(R.id.tvFechaSeleccionada2);

        Intent i = getIntent();

        String nombre = i.getStringExtra("NOMBRE");
        int user_id = i.getIntExtra("USER_ID",0);
        String fecha_creacion = i.getStringExtra("FECHA_CREACION");

        ArrayList<String> datos = usbdh.obtenerUserId();
        ArrayAdapter<String> adaptador= new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,datos);
        spinner.setAdapter(adaptador);


        etNombreEditar.setText(nombre);
        spinner.setSelection(adaptador.getPosition(String.valueOf(user_id)));
        tvFechaSeleccionada.setText(fecha_creacion);
    }

    public void clickAceptarEdicionEquipo(View view){
        Intent i = new Intent(this, ActividadUsuarios.class);

        String nombre=etNombreEditar.getText().toString();
        int user_id= Integer.parseInt(spinner.getSelectedItem().toString());
        String fecha_creacion=tvFechaSeleccionada.getText().toString();


        i.putExtra("NOMBRE",nombre);
        i.putExtra("USER_ID",user_id);
        i.putExtra("FECHA_CREACION",fecha_creacion);

        setResult(RESULT_OK, i);
        finish();
    }

    public void clickCambiarFecha(View view){
        mostrarDatePicker();
    }

    private void mostrarDatePicker() {
        // Obtener la fecha actual
        final Calendar calendario = Calendar.getInstance();
        String fechaTextView  = tvFechaSeleccionada.getText().toString();
        int anio = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        if (!fechaTextView .isEmpty()) {

            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
                Date fecha = sdf.parse(fechaTextView);
                calendario.setTime(fecha);
                anio = calendario.get(Calendar.YEAR);
                mes = calendario.get(Calendar.MONTH);
                dia = calendario.get(Calendar.DAY_OF_MONTH);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        // Crear el DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        // Mostrar la fecha en el TextView
                        String fechaSeleccionada = String.format(Locale.getDefault(), "%04d/%02d/%02d", year, month + 1, dayOfMonth);
                        tvFechaSeleccionada.setText(fechaSeleccionada);
                    }
                },
                anio, mes, dia
        );

        // Mostrar el diálogo
        datePickerDialog.show();
    }
}