
package com.udh.appdeportes;

import android.os.Bundle;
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

public class PartidoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_partido);

        Spinner spEquipoLocal = findViewById(R.id.spEquipoLocal);
        Spinner spEquipoVisitante = findViewById(R.id.spEquipoVisitante);
        Spinner spTorneo = findViewById(R.id.spTorneo);
        Spinner spEstadoPartido = findViewById(R.id.spEstadoPartido);

        EditText etFechaPartido = findViewById(R.id.etFechaPartido);
        EditText etHoraPartido = findViewById(R.id.etHoraPartido);
        EditText etLugarPartido = findViewById(R.id.etLugarPartido);

        Button btnGuardarPartido = findViewById(R.id.btnGuardarPartido);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        ArrayList<String> nombresEquipos = new ArrayList<>();
        nombresEquipos.add("Seleccione equipo");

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

        spEquipoLocal.setAdapter(adapterEquipos);
        spEquipoVisitante.setAdapter(adapterEquipos);

        ArrayList<String> nombresTorneos = new ArrayList<>();
        nombresTorneos.add("Seleccione torneo");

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
                "En curso",
                "Finalizado"
        };

        ArrayAdapter<String> adapterEstados = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                estados
        );

        adapterEstados.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spEstadoPartido.setAdapter(adapterEstados);

        btnGuardarPartido.setOnClickListener(v -> {

            String fecha = etFechaPartido.getText().toString();
            String hora = etHoraPartido.getText().toString();
            String lugar = etLugarPartido.getText().toString();
            String estado = spEstadoPartido.getSelectedItem().toString();

            if (nombresEquipos.size() == 1 || nombresTorneos.size() == 1) {

                Toast.makeText(this, "Primero registre equipos y torneos", Toast.LENGTH_SHORT).show();

            } else if (fecha.isEmpty() || hora.isEmpty() || lugar.isEmpty()
                    || spEquipoLocal.getSelectedItemPosition() == 0
                    || spEquipoVisitante.getSelectedItemPosition() == 0
                    || spTorneo.getSelectedItemPosition() == 0
                    || spEstadoPartido.getSelectedItemPosition() == 0) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else if (spEquipoLocal.getSelectedItemPosition()
                    == spEquipoVisitante.getSelectedItemPosition()) {

                Toast.makeText(this, "Seleccione dos equipos diferentes", Toast.LENGTH_SHORT).show();

            } else {

                Equipo equipoLocal = Equipo.listaEquipos.get(
                        spEquipoLocal.getSelectedItemPosition() - 1
                );

                Equipo equipoVisitante = Equipo.listaEquipos.get(
                        spEquipoVisitante.getSelectedItemPosition() - 1
                );

                Torneo torneo = Torneo.listaTorneos.get(
                        spTorneo.getSelectedItemPosition() - 1
                );

                int idPartido = Partido.listaPartidos.size() + 1;

                Partido partido = new Partido(
                        idPartido,
                        fecha,
                        hora,
                        lugar,
                        estado,
                        equipoLocal,
                        equipoVisitante,
                        torneo
                );

                Partido.listaPartidos.add(partido);

                Toast.makeText(this, "Partido guardado correctamente", Toast.LENGTH_SHORT).show();

                etFechaPartido.setText("");
                etHoraPartido.setText("");
                etLugarPartido.setText("");

                spEquipoLocal.setSelection(0);
                spEquipoVisitante.setSelection(0);
                spTorneo.setSelection(0);
                spEstadoPartido.setSelection(0);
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
