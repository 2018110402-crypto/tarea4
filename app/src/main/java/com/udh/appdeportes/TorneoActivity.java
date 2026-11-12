package com.udh.appdeportes;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.Intent;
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
                Intent intent = new Intent(TorneoActivity.this, ListaTorneosActivity.class);
                intent.putExtra("nombre", nombreTorneo);
                intent.putExtra("fechaInicio", fechaInicio);
                intent.putExtra("fechaFin", fechaFin);
                intent.putExtra("estado", estado);
                startActivity(intent);;
            }

        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}