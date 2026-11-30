package com.udh.appdeportes;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AsignarParticipanteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_asignar_participante);

        Spinner spEquipo = findViewById(R.id.spEquipo);
        Spinner spParticipante = findViewById(R.id.spParticipante);
        Button btnAsignarParticipante = findViewById(R.id.btnAsignarParticipante);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        ArrayList<String> equipos = new ArrayList<>();
        equipos.add("Seleccione equipo");

        for (Equipo equipo : Equipo.listaEquipos) {
            equipos.add(equipo.getNombre());
        }

        ArrayAdapter<String> adapterEquipo = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                equipos
        );

        adapterEquipo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEquipo.setAdapter(adapterEquipo);

        ArrayList<String> participantes = new ArrayList<>();
        participantes.add("Seleccione participante");

        for (Participante participante : Participante.listaParticipantes) {
            participantes.add(participante.getNombres() + " " + participante.getApellidos());
        }

        ArrayAdapter<String> adapterParticipante = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                participantes
        );

        adapterParticipante.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spParticipante.setAdapter(adapterParticipante);

        btnAsignarParticipante.setOnClickListener(v -> {

            if (spEquipo.getSelectedItemPosition() == 0
                    || spParticipante.getSelectedItemPosition() == 0) {

                Toast.makeText(this, "Seleccione un equipo y un participante", Toast.LENGTH_SHORT).show();

            } else {

                int posicionEquipo = spEquipo.getSelectedItemPosition() - 1;
                int posicionParticipante = spParticipante.getSelectedItemPosition() - 1;

                Equipo equipoSeleccionado = Equipo.listaEquipos.get(posicionEquipo);
                Participante participanteSeleccionado = Participante.listaParticipantes.get(posicionParticipante);

                boolean asignado = false;

                for (Equipo equipo : Equipo.listaEquipos) {
                    for (Participante participante : equipo.getParticipantes()) {
                        if (participante.getIdParticipante() == participanteSeleccionado.getIdParticipante()) {
                            asignado = true;
                            break;
                        }
                    }

                    if (asignado) {
                        break;
                    }
                }

                if (asignado) {

                    Toast.makeText(this, "El participante ya está asignado a un equipo", Toast.LENGTH_SHORT).show();

                } else {

                    equipoSeleccionado.agregarParticipante(participanteSeleccionado);

                    Toast.makeText(this, "Participante asignado correctamente", Toast.LENGTH_SHORT).show();

                    spEquipo.setSelection(0);
                    spParticipante.setSelection(0);
                }
            }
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