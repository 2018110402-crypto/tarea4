package com.udh.appdeportes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ParticipanteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_participante);

        EditText etNombre = findViewById(R.id.etNombre);
        EditText etApellidos = findViewById(R.id.etApellidos);
        EditText etCorreo = findViewById(R.id.etCorreo);
        EditText etTelefono = findViewById(R.id.etTelefono);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnVerParticipantes = findViewById(R.id.btnVerParticipantes);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        btnGuardar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString();
            String apellidos = etApellidos.getText().toString();
            String correo = etCorreo.getText().toString();
            String telefono = etTelefono.getText().toString();

            if (nombre.isEmpty() || apellidos.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else {

                int idParticipante = Participante.listaParticipantes.size() + 1;

                Participante participante = new Participante(
                        idParticipante,
                        nombre,
                        apellidos,
                        correo,
                        telefono
                );

                Participante.listaParticipantes.add(participante);

                Toast.makeText(this, "Participante registrado correctamente", Toast.LENGTH_SHORT).show();

                etNombre.setText("");
                etApellidos.setText("");
                etCorreo.setText("");
                etTelefono.setText("");
            }
        });

        btnVerParticipantes.setOnClickListener(v -> {
            Intent intent = new Intent(ParticipanteActivity.this, ListaParticipantesActivity.class);
            startActivity(intent);
        });

        btnRegresar.setOnClickListener(v -> {
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}