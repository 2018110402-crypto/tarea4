package com.udh.appdeportes;

import android.content.Intent;
import android.net.Uri;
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

public class NotificacionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notificacion);

        EditText etCorreo = findViewById(R.id.etCorreo);
        Spinner spPartido = findViewById(R.id.spPartido);
        Button btnEnviarCorreo = findViewById(R.id.btnEnviarCorreo);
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

        btnEnviarCorreo.setOnClickListener(v -> {

            String correo = etCorreo.getText().toString().trim();

            if (correo.isEmpty() || spPartido.getSelectedItemPosition() == 0) {

                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();

            } else {

                int posicion = spPartido.getSelectedItemPosition() - 1;
                Partido partido = Partido.listaPartidos.get(posicion);

                String asunto = "Recordatorio de partido - AppDeportes";

                String mensaje = "Te recordamos que tienes un partido programado.\n\n"
                        + "Equipos: " + partido.getEquipoLocal().getNombre()
                        + " vs " + partido.getEquipoVisitante().getNombre() + "\n"
                        + "Torneo: " + partido.getTorneo().getNombre() + "\n"
                        + "Fecha: " + partido.getFecha() + "\n"
                        + "Hora: " + partido.getHora() + "\n"
                        + "Lugar: " + partido.getLugar();

                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:"));
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{correo});
                intent.putExtra(Intent.EXTRA_SUBJECT, asunto);
                intent.putExtra(Intent.EXTRA_TEXT, mensaje);

                startActivity(intent);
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