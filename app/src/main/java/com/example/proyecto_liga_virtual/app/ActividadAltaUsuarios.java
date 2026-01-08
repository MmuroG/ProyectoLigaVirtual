package com.example.proyecto_liga_virtual.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;

public class ActividadAltaUsuarios extends AppCompatActivity {

    EditText etNombre,etApellido1,etApellido2,etEmail;
    BDHelper usbdh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_alta_usuarios);

        usbdh=new BDHelper(this,"DBLiga", null,1);

        etNombre=findViewById(R.id.etNombre);
        etApellido1=findViewById(R.id.etApellido1);
        etApellido2=findViewById(R.id.etApellido2);
        etEmail=findViewById(R.id.etEmail);

    }
    public void clickAceptarAltaUsuario(View view){
        Intent i = new Intent(this, ActividadUsuarios.class);

        String nombre=etNombre.getText().toString();
        String apellido1=etApellido1.getText().toString();
        String apellido2=etApellido2.getText().toString();
        String email=etEmail.getText().toString();


        i.putExtra("NOMBRE",nombre);
        i.putExtra("APELLIDO1",apellido1);
        i.putExtra("APELLIDO2",apellido2);
        i.putExtra("EMAIL",email);

        setResult(RESULT_OK, i);
        finish();
    }

}