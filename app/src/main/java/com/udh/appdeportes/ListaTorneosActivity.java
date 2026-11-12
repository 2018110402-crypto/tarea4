package com.udh.appdeportes;

import android.os.Bundle;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListaTorneosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_torneos);

        RecyclerView rvTorneos = findViewById(R.id.rvTorneos);
        ArrayList<Torneo> misTorneos = new ArrayList<>();
        Intent intent = getIntent();

        String nombre = intent.getStringExtra("nombre");
        String fechaInicio = intent.getStringExtra("fechaInicio");
        String fechaFin = intent.getStringExtra("fechaFin");
        String estado = intent.getStringExtra("estado");

        misTorneos.add(new Torneo(nombre, fechaInicio, fechaFin, estado));
        rvTorneos.setLayoutManager(new LinearLayoutManager(this));

        TorneoAdapter adapter = new TorneoAdapter(misTorneos);

        rvTorneos.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}