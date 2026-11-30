package com.udh.appdeportes;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EquipoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_equipo);

        EditText etNombreEquipo = findViewById(R.id.etNombreEquipo);
        EditText etCategoria = findViewById(R.id.etCategoria);
        EditText etEntrenador = findViewById(R.id.etEntrenador);

        Button btnGuardarEquipo = findViewById(R.id.btnGuardarEquipo);
        Button btnVerEquipos = findViewById(R.id.btnVerEquipos);
        Button btnAsignarParticipantes = findViewById(R.id.btnAsignarParticipantes);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        btnGuardarEquipo.setOnClickListener(v -> {

            String nombre = etNombreEquipo.getText().toString();
            String categoria = etCategoria.getText().toString();
            String entrenador = etEntrenador.getText().toString();

            if (nombre.isEmpty() || categoria.isEmpty() || entrenador.isEmpty()) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else {

                int idEquipo = Equipo.listaEquipos.size() + 1;

                Equipo equipo = new Equipo(idEquipo, nombre, categoria, entrenador);
                Equipo.listaEquipos.add(equipo);

                Toast.makeText(this, "Equipo guardado correctamente", Toast.LENGTH_SHORT).show();

                etNombreEquipo.setText("");
                etCategoria.setText("");
                etEntrenador.setText("");
            }
        });

        btnVerEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(EquipoActivity.this, ListaEquiposActivity.class);
            startActivity(intent);
        });

        btnAsignarParticipantes.setOnClickListener(v -> {
            Intent intent = new Intent(EquipoActivity.this, AsignarParticipanteActivity.class);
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