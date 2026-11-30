package com.udh.appdeportes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuPartidosResultadosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_partidos_resultados);

        Button btnProgramarPartido = findViewById(R.id.btnProgramarPartido);
        Button btnVerPartidos = findViewById(R.id.btnVerPartidos);
        Button btnRegistrarResultado = findViewById(R.id.btnRegistrarResultado);
        Button btnVerResultados = findViewById(R.id.btnVerResultados);
        Button btnRegresarMenu = findViewById(R.id.btnRegresarMenu);

        btnProgramarPartido.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MenuPartidosResultadosActivity.this,
                    PartidoActivity.class
            );
            startActivity(intent);
        });

        btnVerPartidos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MenuPartidosResultadosActivity.this,
                    ListaPartidosActivity.class
            );
            startActivity(intent);
        });

        btnRegistrarResultado.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MenuPartidosResultadosActivity.this,
                    ResultadoActivity.class
            );
            startActivity(intent);
        });

        btnVerResultados.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MenuPartidosResultadosActivity.this,
                    ListaResultadosActivity.class
            );
            startActivity(intent);
        });

        btnRegresarMenu.setOnClickListener(v -> {
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}