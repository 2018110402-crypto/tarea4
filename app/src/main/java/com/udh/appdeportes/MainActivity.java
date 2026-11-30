
package com.udh.appdeportes;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnParticipantes = findViewById(R.id.btnParticipantes);
        Button btnTorneos = findViewById(R.id.btnTorneos);
        Button btnEquipos = findViewById(R.id.btnEquipos);
        Button btnInscripciones = findViewById(R.id.btnInscripciones);
        Button btnPartidosyResultados = findViewById(R.id.btnPartidosyResultados);
        Button btnNotificaciones = findViewById(R.id.btnNotificaciones);

        btnParticipantes.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ParticipanteActivity.class);
            startActivity(intent);
        });

        btnTorneos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuTorneosActivity.class);
            startActivity(intent);
        });

        btnEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EquipoActivity.class);
            startActivity(intent);
        });

        btnInscripciones.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InscripcionActivity.class);
            startActivity(intent);
        });

        btnPartidosyResultados.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuPartidosResultadosActivity.class);
            startActivity(intent);
        });

        btnNotificaciones.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NotificacionActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
