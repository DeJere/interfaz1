package com.example.interfaz1;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText txtCedula, txtNombres, txtFecha, txtCiudad, txtCorreo, txtTelefono;
    RadioGroup rgGenero;
    RadioButton rbMasculino, rbFemenino;
    Button btnLimpiar, btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtCedula = findViewById(R.id.txtCedula);
        txtNombres = findViewById(R.id.txtNombres);
        txtFecha = findViewById(R.id.txtFecha);
        txtCiudad = findViewById(R.id.txtCiudad);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtTelefono = findViewById(R.id.txtTelefono);

        rgGenero = findViewById(R.id.rgGenero);
        rbMasculino = findViewById(R.id.rbMasculino);
        rbFemenino = findViewById(R.id.rbFemenino);

        btnLimpiar = findViewById(R.id.btnLimpiar);
        btnEnviar = findViewById(R.id.btnEnviar);


        txtFecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int anio = c.get(Calendar.YEAR);
                int mes = c.get(Calendar.MONTH);
                int dia = c.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                String fechaSeleccionada = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                                txtFecha.setText(fechaSeleccionada);
                                txtFecha.setError(null);
                            }
                        },
                        anio, mes, dia);
                datePickerDialog.show();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtCedula.setText("");
                txtNombres.setText("");
                txtFecha.setText("");
                txtCiudad.setText("");
                txtCorreo.setText("");
                txtTelefono.setText("");
                rgGenero.clearCheck();
                txtCedula.requestFocus();
                Toast.makeText(MainActivity.this, "Todo limpio", Toast.LENGTH_SHORT).show();
            }
        });


        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String cedula = txtCedula.getText().toString();
                String nombres = txtNombres.getText().toString();
                String fecha = txtFecha.getText().toString();
                String ciudad = txtCiudad.getText().toString();
                String correo = txtCorreo.getText().toString();
                String telefono = txtTelefono.getText().toString();


                if (cedula.isEmpty() || cedula.length() != 10) {
                    txtCedula.setError("Cédula incorrecta (debe tener 10 dígitos)");
                    return;
                }


                if (nombres.isEmpty()) {
                    txtNombres.setError("Escriba sus nombres");
                    return;
                }

                if (!nombres.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                    txtNombres.setError("El nombre solo puede tener letras");
                    return;
                }


                if (fecha.isEmpty()) {
                    txtFecha.setError("Seleccione una fecha");
                    return;
                }


                if (ciudad.isEmpty()) {
                    txtCiudad.setError("Falta la ciudad");
                    return;
                }


                String generoSeleccionado = "";
                if (rbMasculino.isChecked()) {
                    generoSeleccionado = "Masculino";
                } else if (rbFemenino.isChecked()) {
                    generoSeleccionado = "Femenino";
                } else {
                    Toast.makeText(MainActivity.this, "Seleccione el género", Toast.LENGTH_SHORT).show();
                    return;
                }


                if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    txtCorreo.setError("Correo inválido");
                    return;
                }

                if (telefono.isEmpty()) {
                    txtTelefono.setError("Falta el teléfono");
                    return;
                }

                Intent intent = new Intent(MainActivity.this, DetalleActividad.class);
                intent.putExtra("dato_cedula", cedula);
                intent.putExtra("dato_nombres", nombres);
                intent.putExtra("dato_fecha", fecha);
                intent.putExtra("dato_ciudad", ciudad);
                intent.putExtra("dato_genero", generoSeleccionado);
                intent.putExtra("dato_correo", correo);
                intent.putExtra("dato_telefono", telefono);

                startActivity(intent);
            }
        });
    }
}