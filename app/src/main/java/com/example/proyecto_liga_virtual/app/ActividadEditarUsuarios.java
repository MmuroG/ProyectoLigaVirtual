package com.example.proyecto_liga_virtual.app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyecto_liga_virtual.BBDD.BDHelper;
import com.example.proyecto_liga_virtual.R;

public class ActividadEditarUsuarios extends AppCompatActivity {

    EditText etNombreEditar,etApellido1Editar,etApellido2Editar,etEmailEditar;
    BDHelper usbdh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividad_editar_usuarios);
        usbdh=new BDHelper(this,"DBLiga", null,1);

        etNombreEditar=findViewById(R.id.etNombreEditar);
        etApellido1Editar=findViewById(R.id.etApellido1Editar);
        etApellido2Editar=findViewById(R.id.etApellido2Editar);
        etEmailEditar=findViewById(R.id.etEmailEditar);

        Intent i = getIntent();

        String nombre = i.getStringExtra("NOMBRE");
        String apellido1 = i.getStringExtra("APELLIDO1");
        String apellido2 = i.getStringExtra("APELLIDO2");
        String email = i.getStringExtra("EMAIL");



        etNombreEditar.setText(nombre);
        etApellido1Editar.setText(apellido1);
        etApellido2Editar.setText(apellido2);
        etEmailEditar.setText(email);


    }
    public void clickEditarUsuario(View view){
        Intent i = new Intent(this, ActividadUsuarios.class);

        String nombre=etNombreEditar.getText().toString();
        String apellido1=etApellido1Editar.getText().toString();
        String apellido2=etApellido2Editar.getText().toString();
        String email=etEmailEditar.getText().toString();


        i.putExtra("NOMBRE",nombre);
        i.putExtra("APELLIDO1",apellido1);
        i.putExtra("APELLIDO2",apellido2);
        i.putExtra("EMAIL",email);

        setResult(RESULT_OK, i);
        finish();
    }
}