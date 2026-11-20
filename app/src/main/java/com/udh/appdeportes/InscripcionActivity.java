
package com.udh.appdeportes;

import android.os.Bundle;
import android.content.Intent;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class InscripcionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inscripcion);

        Spinner spEquipo = findViewById(R.id.spEquipo);
        Spinner spTorneo = findViewById(R.id.spTorneo);
        Spinner spEstadoInscripcion = findViewById(R.id.spEstadoInscripcion);

        EditText etFechaInscripcion = findViewById(R.id.etFechaInscripcion);

        Button btnGuardarInscripcion = findViewById(R.id.btnGuardarInscripcion);
        Button btnVerInscripciones = findViewById(R.id.btnVerInscripciones);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        ArrayList<String> nombresEquipos = new ArrayList<>();
        nombresEquipos.add("Seleccione un equipo");

        for (Equipo equipo : Equipo.listaEquipos) {
            nombresEquipos.add(equipo.getNombre());
        }

        ArrayAdapter<String> adapterEquipos = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                nombresEquipos
        );

        adapterEquipos.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spEquipo.setAdapter(adapterEquipos);

        ArrayList<String> nombresTorneos = new ArrayList<>();
        nombresTorneos.add("Seleccione un torneo");

        for (Torneo torneo : Torneo.listaTorneos) {
            nombresTorneos.add(torneo.getNombre());
        }

        ArrayAdapter<String> adapterTorneos = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                nombresTorneos
        );

        adapterTorneos.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spTorneo.setAdapter(adapterTorneos);

        String[] estados = {
                "Seleccione estado",
                "Pendiente",
                "Confirmado",
                "Cancelada"
        };

        ArrayAdapter<String> adapterEstados = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                estados
        );

        adapterEstados.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spEstadoInscripcion.setAdapter(adapterEstados);

        btnGuardarInscripcion.setOnClickListener(v -> {

            String fechaInscripcion = etFechaInscripcion.getText().toString();
            String estado = spEstadoInscripcion.getSelectedItem().toString();

            if (nombresEquipos.size() == 1 || nombresTorneos.size() == 1) {

                Toast.makeText(this, "Primero registre equipos y torneos", Toast.LENGTH_SHORT).show();

            } else if (fechaInscripcion.isEmpty()
                    || spEquipo.getSelectedItemPosition() == 0
                    || spTorneo.getSelectedItemPosition() == 0
                    || spEstadoInscripcion.getSelectedItemPosition() == 0) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else {

                Equipo equipoSeleccionado = Equipo.listaEquipos.get(
                        spEquipo.getSelectedItemPosition() - 1
                );

                Torneo torneoSeleccionado = Torneo.listaTorneos.get(
                        spTorneo.getSelectedItemPosition() - 1
                );

                int idInscripcion = Inscripcion.listaInscripciones.size() + 1;

                Inscripcion inscripcion = new Inscripcion(
                        idInscripcion,
                        fechaInscripcion,
                        estado,
                        equipoSeleccionado,
                        torneoSeleccionado
                );

                Inscripcion.listaInscripciones.add(inscripcion);

                Toast.makeText(this, "Inscripción guardada correctamente", Toast.LENGTH_SHORT).show();

                etFechaInscripcion.setText("");
                spEquipo.setSelection(0);
                spTorneo.setSelection(0);
                spEstadoInscripcion.setSelection(0);
            }
        });

        btnVerInscripciones.setOnClickListener(v -> {
            Intent intent = new Intent(InscripcionActivity.this, ListaInscripcionesActivity.class);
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
