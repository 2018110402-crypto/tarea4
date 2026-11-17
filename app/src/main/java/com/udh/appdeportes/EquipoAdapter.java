
package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder> {

    private List<Equipo> misEquipos;

    public EquipoAdapter(List<Equipo> misEquipos) {
        this.misEquipos = misEquipos;
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_equipo, parent, false);

        EquipoViewHolder vh = new EquipoViewHolder(v);

        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {

        holder.tvNombreEquipo.setText(this.misEquipos.get(position).getNombre());
        holder.tvCategoriaEquipo.setText(this.misEquipos.get(position).getCategoria());
        holder.tvEntrenadorEquipo.setText(this.misEquipos.get(position).getEntrenador());

    }

    @Override
    public int getItemCount() {
        return this.misEquipos.size();
    }

    public class EquipoViewHolder extends RecyclerView.ViewHolder {

        public TextView tvNombreEquipo;
        public TextView tvCategoriaEquipo;
        public TextView tvEntrenadorEquipo;

        public EquipoViewHolder(View v) {
            super(v);

            tvNombreEquipo = v.findViewById(R.id.tvNombreEquipo);
            tvCategoriaEquipo = v.findViewById(R.id.tvCategoriaEquipo);
            tvEntrenadorEquipo = v.findViewById(R.id.tvEntrenadorEquipo);
        }
    }
}
