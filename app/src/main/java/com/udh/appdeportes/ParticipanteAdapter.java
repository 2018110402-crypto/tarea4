package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ParticipanteAdapter extends RecyclerView.Adapter<ParticipanteAdapter.ParticipanteViewHolder> {

    private List<Participante> misParticipantes;

    public ParticipanteAdapter(List<Participante> misParticipantes) {
        this.misParticipantes = misParticipantes;
    }

    @NonNull
    @Override
    public ParticipanteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_participante, parent, false);
        ParticipanteViewHolder vh = new ParticipanteViewHolder(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull ParticipanteViewHolder holder, int position) {
        Participante participante = misParticipantes.get(position);

        holder.tvNombreParticipante.setText(
                participante.getNombres() + " " + participante.getApellidos()
        );

        holder.tvCorreoParticipante.setText(participante.getCorreo());
        holder.tvTelefonoParticipante.setText(participante.getTelefono());
    }

    @Override
    public int getItemCount() {
        return misParticipantes.size();
    }

    public class ParticipanteViewHolder extends RecyclerView.ViewHolder {

        public TextView tvNombreParticipante, tvCorreoParticipante, tvTelefonoParticipante;

        public ParticipanteViewHolder(View v) {
            super(v);

            tvNombreParticipante = v.findViewById(R.id.tvNombreParticipante);
            tvCorreoParticipante = v.findViewById(R.id.tvCorreoParticipante);
            tvTelefonoParticipante = v.findViewById(R.id.tvTelefonoParticipante);
        }
    }
}