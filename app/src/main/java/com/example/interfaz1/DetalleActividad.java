package com.example.interfaz1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;


public class DetalleActividad extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);


        TextView tvResultados = findViewById(R.id.tvResultados);


        Bundle extras = getIntent().getExtras();


        if (extras != null) {
            String cedula = extras.getString("dato_cedula");
            String nombres = extras.getString("dato_nombres");
            String fecha = extras.getString("dato_fecha");
            String ciudad = extras.getString("dato_ciudad");
            String genero = extras.getString("dato_genero");
            String correo = extras.getString("dato_correo");
            String telefono = extras.getString("dato_telefono");

            String informe =
                    "Cédula: " + cedula + "\n" +
                    "Nombres: " + nombres + "\n" +
                    "Fecha Nac: " + fecha + "\n" +
                    "Ciudad: " + ciudad + "\n" +
                    "Género: " + genero + "\n" +
                    "Correo: " + correo + "\n" +
                    "Teléfono: " + telefono;

            tvResultados.setText(informe);
        }
    }
}