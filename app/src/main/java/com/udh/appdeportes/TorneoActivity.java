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

public class TorneoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_torneo);

        EditText etNombreTorneo = findViewById(R.id.etNombreTorneo);
        EditText etFechaInicio = findViewById(R.id.etFechaInicio);
        EditText etFechaFin = findViewById(R.id.etFechaFin);
        Spinner spEstado = findViewById(R.id.spEstado);
        Button btnGuardarTorneo = findViewById(R.id.btnGuardarTorneo);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        String[] estados = {"Pendiente", "En curso", "Finalizado"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                estados
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spEstado.setAdapter(adapter);

        btnGuardarTorneo.setOnClickListener(v -> {
            String nombreTorneo = etNombreTorneo.getText().toString();
            String fechaInicio = etFechaInicio.getText().toString();
            String fechaFin = etFechaFin.getText().toString();
            String estado = spEstado.getSelectedItem().toString();

            if (nombreTorneo.isEmpty() || fechaInicio.isEmpty() || fechaFin.isEmpty() || estado.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                Torneo torneo = new Torneo(nombreTorneo, fechaInicio, fechaFin, estado);
                Torneo.listaTorneos.add(torneo);

                Toast.makeText(this, "Torneo guardado correctamente", Toast.LENGTH_SHORT).show();
                finish();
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