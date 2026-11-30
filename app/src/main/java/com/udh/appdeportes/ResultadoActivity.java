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

public class ResultadoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);

        Spinner spPartido = findViewById(R.id.spPartido);
        EditText etPuntuacionLocal = findViewById(R.id.etPuntuacionLocal);
        EditText etPuntuacionVisitante = findViewById(R.id.etPuntuacionVisitante);
        Button btnGuardarResultado = findViewById(R.id.btnGuardarResultado);
        Button btnRegresar = findViewById(R.id.btnRegresar);

        ArrayList<String> partidos = new ArrayList<>();
        partidos.add("Seleccione partido");

        for (Partido partido : Partido.listaPartidos) {
            String nombre = partido.getEquipoLocal().getNombre()
                    + " vs " + partido.getEquipoVisitante().getNombre()
                    + " - " + partido.getTorneo().getNombre();

            partidos.add(nombre);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                partidos
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPartido.setAdapter(adapter);

        btnGuardarResultado.setOnClickListener(v -> {

            String puntuacionLocal = etPuntuacionLocal.getText().toString();
            String puntuacionVisitante = etPuntuacionVisitante.getText().toString();

            if (spPartido.getSelectedItemPosition() == 0
                    || puntuacionLocal.isEmpty()
                    || puntuacionVisitante.isEmpty()) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else {

                int posicion = spPartido.getSelectedItemPosition() - 1;
                Partido partidoSeleccionado = Partido.listaPartidos.get(posicion);

                boolean existeResultado = false;

                for (Resultado resultado : Resultado.listaResultados) {
                    if (resultado.getPartido() == partidoSeleccionado) {
                        existeResultado = true;
                        break;
                    }
                }

                if (existeResultado) {

                    Toast.makeText(this, "Este partido ya tiene un resultado", Toast.LENGTH_SHORT).show();

                } else {

                    int local = Integer.parseInt(puntuacionLocal);
                    int visitante = Integer.parseInt(puntuacionVisitante);

                    int idResultado = Resultado.listaResultados.size() + 1;

                    Resultado resultado = new Resultado(
                            idResultado,
                            local,
                            visitante,
                            partidoSeleccionado
                    );

                    Resultado.listaResultados.add(resultado);

                    Toast.makeText(this, "Resultado registrado correctamente", Toast.LENGTH_SHORT).show();

                    spPartido.setSelection(0);
                    etPuntuacionLocal.setText("");
                    etPuntuacionVisitante.setText("");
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