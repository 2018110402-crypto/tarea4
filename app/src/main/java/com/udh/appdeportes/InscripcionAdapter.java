
package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InscripcionAdapter extends RecyclerView.Adapter<InscripcionAdapter.InscripcionViewHolder> {

    private List<Inscripcion> misInscripciones;

    public InscripcionAdapter(List<Inscripcion> misInscripciones) {
        this.misInscripciones = misInscripciones;
    }

    @NonNull
    @Override
    public InscripcionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inscripcion, parent, false);

        InscripcionViewHolder vh = new InscripcionViewHolder(v);

        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull InscripcionViewHolder holder, int position) {

        holder.tvEquipo.setText(this.misInscripciones.get(position).getEquipo().getNombre());
        holder.tvTorneo.setText(this.misInscripciones.get(position).getTorneo().getNombre());
        holder.tvFechaInscripcion.setText(this.misInscripciones.get(position).getFechaInscripcion());
        holder.tvEstadoInscripcion.setText(this.misInscripciones.get(position).getEstado());

    }

    @Override
    public int getItemCount() {
        return this.misInscripciones.size();
    }

    public class InscripcionViewHolder extends RecyclerView.ViewHolder {

        public TextView tvEquipo;
        public TextView tvTorneo;
        public TextView tvFechaInscripcion;
        public TextView tvEstadoInscripcion;

        public InscripcionViewHolder(View v) {
            super(v);

            tvEquipo = v.findViewById(R.id.tvEquipo);
            tvTorneo = v.findViewById(R.id.tvTorneo);
            tvFechaInscripcion = v.findViewById(R.id.tvFechaInscripcion);
            tvEstadoInscripcion = v.findViewById(R.id.tvEstadoInscripcion);
        }
    }
}
