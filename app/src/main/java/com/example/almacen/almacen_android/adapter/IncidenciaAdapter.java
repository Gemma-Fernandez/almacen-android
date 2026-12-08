package com.example.almacen.almacen_android.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.domain.Incidencia;
import com.example.almacen.almacen_android.util.Constants;
import com.example.almacen.almacen_android.view.IncidenciaFormView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class IncidenciaAdapter extends RecyclerView.Adapter<IncidenciaAdapter.IncidenciaHolder> {

    private List<Incidencia> incidenciaList;

    public IncidenciaAdapter(List<Incidencia> incidenciaList) {
        this.incidenciaList = incidenciaList;
    }

    @NonNull
    @Override
    public IncidenciaHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.incidencia_item, parent, false);
        return new IncidenciaHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IncidenciaHolder holder, int position) {
        Incidencia incidencia = incidenciaList.get(position);

        holder.tvTitulo.setText(incidencia.getTitulo());

        //fecha se guarda "2026-12-08" y se muestra "08/12/2026"
        String fecha = incidencia.getFecha();
        if (fecha != null) {
            fecha = LocalDate.parse(fecha).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        holder.tvFecha.setText(fecha);

        holder.tvUrgente.setVisibility(incidencia.isUrgente() ? View.VISIBLE : View.GONE);
        holder.cbResuelta.setChecked(incidencia.isResuelta());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), IncidenciaFormView.class);
            intent.putExtra(Constants.EXTRA_INCIDENCIA, incidencia);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return incidenciaList.size();
    }

    public static class IncidenciaHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo;
        TextView tvFecha;
        TextView tvUrgente;
        CheckBox cbResuelta;

        public IncidenciaHolder(@NonNull View view) {
            super(view);
            tvTitulo = view.findViewById(R.id.tvTitulo);
            tvFecha = view.findViewById(R.id.tvFecha);
            tvUrgente = view.findViewById(R.id.tvUrgente);
            cbResuelta = view.findViewById(R.id.cbResuelta);
        }
    }
}
