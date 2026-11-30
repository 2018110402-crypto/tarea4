package com.udh.appdeportes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResultadoAdapter extends RecyclerView.Adapter<ResultadoAdapter.ResultadoViewHolder> {

    private List<Resultado> misResultados;

    public ResultadoAdapter(List<Resultado> misResultados) {
        this.misResultados = misResultados;
    }

    @NonNull
    @Override
    public ResultadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_resultado, parent, false);
        ResultadoViewHolder vh = new ResultadoViewHolder(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(@NonNull ResultadoViewHolder holder, int position) {

        Resultado resultado = misResultados.get(position);
        Partido partido = resultado.getPartido();

        holder.tvEquiposResultado.setText(
                partido.getEquipoLocal().getNombre() + " vs " +
                        partido.getEquipoVisitante().getNombre()
        );

        holder.tvMarcador.setText(
                resultado.getPuntuacionLocal() + " - " +
                        resultado.getPuntuacionVisitante()
        );

        holder.tvTorneoResultado.setText(partido.getTorneo().getNombre());

        holder.tvFechaResultado.setText(partido.getFecha());
    }

    @Override
    public int getItemCount() {
        return misResultados.size();
    }

    public class ResultadoViewHolder extends RecyclerView.ViewHolder {

        public TextView tvEquiposResultado, tvMarcador, tvTorneoResultado, tvFechaResultado;

        public ResultadoViewHolder(View v) {
            super(v);

            tvEquiposResultado = v.findViewById(R.id.tvEquiposResultado);
            tvMarcador = v.findViewById(R.id.tvMarcador);
            tvTorneoResultado = v.findViewById(R.id.tvTorneoResultado);
            tvFechaResultado = v.findViewById(R.id.tvFechaResultado);
        }
    }
}