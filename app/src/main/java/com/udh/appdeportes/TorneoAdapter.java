package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class TorneoAdapter extends RecyclerView.Adapter<TorneoAdapter.TorneoViewHolder> {
    private List<Torneo> misTorneos;
    public TorneoAdapter(List<Torneo> misTorneos) {
        this.misTorneos = misTorneos;
    }
    @NonNull
    @Override
    public TorneoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_torneo, parent, false);

        TorneoViewHolder vh = new TorneoViewHolder(v);

        return vh;
    }
    @Override
    public void onBindViewHolder(@NonNull TorneoViewHolder holder, int position) {

        holder.tvNombre.setText(this.misTorneos.get(position).getNombre());
        holder.tvFechaInicio.setText(this.misTorneos.get(position).getFechaInicio());
        holder.tvFechaFin.setText(this.misTorneos.get(position).getFechaFin());
        holder.tvEstado.setText(this.misTorneos.get(position).getEstado());

    }
    @Override
    public int getItemCount() {
        return this.misTorneos.size();
    }
    public class TorneoViewHolder extends RecyclerView.ViewHolder {
        public TextView tvNombre;
        public TextView tvFechaInicio;
        public TextView tvFechaFin;
        public TextView tvEstado;
        public TorneoViewHolder(View v) {
            super(v);

            tvNombre = v.findViewById(R.id.tvNombre);
            tvFechaInicio = v.findViewById(R.id.tvFechaInicio);
            tvFechaFin = v.findViewById(R.id.tvFechaFin);
            tvEstado = v.findViewById(R.id.tvEstado);
        }
    }
}
