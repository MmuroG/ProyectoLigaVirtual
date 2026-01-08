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

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class ActividadAltaEquipos extends AppCompatActivity {

    EditText etNombre;
    TextView tvFechaSeleccionada;
    Spinner spinner;
    BDHelper usbdh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_alta_equipos);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        etNombre=findViewById(R.id.etNombreEquipo);
        tvFechaSeleccionada=findViewById(R.id.tvFechaSeleccionada);
        spinner=findViewById(R.id.spinner);


        ArrayList<String> datos = usbdh.obtenerUserId();
        ArrayAdapter<String> adaptador= new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,datos);
        spinner.setAdapter(adaptador);
    }

    public void clickAceptarAltaEquipo(View view){
        Intent i = new Intent(this, ActividadUsuarios.class);

        String nombre=etNombre.getText().toString();
        int userId= Integer.parseInt(spinner.getSelectedItem().toString());
        String fecha=tvFechaSeleccionada.getText().toString();


        i.putExtra("NOMBRE",nombre);
        i.putExtra("USER_ID",userId);
        i.putExtra("FECHA_CREACION",fecha);


        setResult(RESULT_OK, i);
        finish();
    }
    public void clickCambiarFecha(View view){
        mostrarDatePicker();
    }

    private void mostrarDatePicker() {
        // Obtener la fecha actual
        final Calendar calendario = Calendar.getInstance();
        int anio = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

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