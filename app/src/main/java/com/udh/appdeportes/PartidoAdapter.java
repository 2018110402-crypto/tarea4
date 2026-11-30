
package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PartidoAdapter extends RecyclerView.Adapter<PartidoAdapter.PartidoViewHolder> {

    private List<Partido> misPartidos;

    public PartidoAdapter(List<Partido> misPartidos) {
        this.misPartidos = misPartidos;
    }

    @NonNull
    @Override
    public PartidoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_partido, parent, false);

        PartidoViewHolder vh = new PartidoViewHolder(v);

        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull PartidoViewHolder holder, int position) {

        holder.tvEquipos.setText(
                this.misPartidos.get(position).getEquipoLocal().getNombre()
                        + " vs "
                        + this.misPartidos.get(position).getEquipoVisitante().getNombre()
        );

        holder.tvTorneoPartido.setText(this.misPartidos.get(position).getTorneo().getNombre());
        holder.tvFechaPartido.setText(this.misPartidos.get(position).getFecha());
        holder.tvHoraPartido.setText(this.misPartidos.get(position).getHora());
        holder.tvLugarPartido.setText(this.misPartidos.get(position).getLugar());
        holder.tvEstadoPartido.setText(this.misPartidos.get(position).getEstado());

    }

    @Override
    public int getItemCount() {
        return this.misPartidos.size();
    }

    public class PartidoViewHolder extends RecyclerView.ViewHolder {

        public TextView tvEquipos;
        public TextView tvTorneoPartido;
        public TextView tvFechaPartido;
        public TextView tvHoraPartido;
        public TextView tvLugarPartido;
        public TextView tvEstadoPartido;

        public PartidoViewHolder(View v) {
            super(v);

            tvEquipos = v.findViewById(R.id.tvEquipos);
            tvTorneoPartido = v.findViewById(R.id.tvTorneoPartido);
            tvFechaPartido = v.findViewById(R.id.tvFechaPartido);
            tvHoraPartido = v.findViewById(R.id.tvHoraPartido);
            tvLugarPartido = v.findViewById(R.id.tvLugarPartido);
            tvEstadoPartido = v.findViewById(R.id.tvEstadoPartido);
        }
    }
}
