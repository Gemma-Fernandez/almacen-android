package com.example.almacen.almacen_android.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.util.Constants;
import com.example.almacen.almacen_android.view.ProveedorFormView;

import java.util.List;

public class ProveedorAdapter extends RecyclerView.Adapter<ProveedorAdapter.ProveedorHolder> {

    private List<Proveedor> proveedorList;

    public ProveedorAdapter(List<Proveedor> proveedorList) {
        this.proveedorList = proveedorList;
    }

    @NonNull
    @Override
    public ProveedorHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.proveedor_item, parent, false);
        return new ProveedorHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProveedorHolder holder, int position) {
        Proveedor proveedor = proveedorList.get(position);

        holder.tvNombreEmpresa.setText(proveedor.getNombreEmpresa());

        String telefono = proveedor.getTelefono() != null ? String.valueOf(proveedor.getTelefono()) : "-";
        holder.tvCifTelefono.setText(holder.itemView.getContext().getString(
                R.string.proveedor_cif_telefono, proveedor.getCif(), telefono));

        holder.rbEvaluacion.setRating(
                proveedor.getEvaluacionCalidad() != null ? proveedor.getEvaluacionCalidad() : 0f);
        holder.cbActivo.setChecked(Boolean.TRUE.equals(proveedor.getActivo()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProveedorFormView.class);
            intent.putExtra(Constants.EXTRA_PROVEEDOR, proveedor);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return proveedorList.size();
    }

    public static class ProveedorHolder extends RecyclerView.ViewHolder {
        TextView tvNombreEmpresa;
        TextView tvCifTelefono;
        RatingBar rbEvaluacion;
        CheckBox cbActivo;

        public ProveedorHolder(@NonNull View view) {
            super(view);
            tvNombreEmpresa = view.findViewById(R.id.tvNombreEmpresa);
            tvCifTelefono = view.findViewById(R.id.tvCifTelefono);
            rbEvaluacion = view.findViewById(R.id.rbEvaluacion);
            cbActivo = view.findViewById(R.id.cbActivo);
        }
    }
}
