package com.example.almacen.almacen_android.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.util.Constants;
import com.example.almacen.almacen_android.view.ProductoDetailView;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoHolder> {

    private List<Producto> productoList;

    public ProductoAdapter(List<Producto> productoList) {
        this.productoList = productoList;
    }

    // Crea la vista de una fila a partir del layout producto_item
    @NonNull
    @Override
    public ProductoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.producto_item, parent, false);
        return new ProductoHolder(view);
    }

    // Rellena una fila con los datos del producto
    @Override
    public void onBindViewHolder(@NonNull ProductoHolder holder, int position) {
        Producto producto = productoList.get(position);
        holder.tvNombre.setText(producto.getNombre());
        holder.tvSku.setText(producto.getCodigoSKU());
        holder.tvPrecioStock.setText(holder.itemView.getContext().getString(
                R.string.producto_precio_stock, producto.getPrecio(), producto.getStock()));
        holder.cbPerecedero.setChecked(Boolean.TRUE.equals(producto.getPerecedero()));
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProductoDetailView.class);
            int id = producto.getId();
            intent.putExtra(Constants.EXTRA_PRODUCTO_ID, id);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productoList.size();
    }

    // Guarda las referencias a las vistas de una fila
    public static class ProductoHolder extends RecyclerView.ViewHolder {
        ImageView ivIcono;
        TextView tvNombre;
        TextView tvSku;
        TextView tvPrecioStock;
        CheckBox cbPerecedero;

        public ProductoHolder(@NonNull View view) {
            super(view);
            ivIcono = view.findViewById(R.id.ivIcono);
            tvNombre = view.findViewById(R.id.tvNombre);
            tvSku = view.findViewById(R.id.tvSku);
            tvPrecioStock = view.findViewById(R.id.tvPrecioStock);
            cbPerecedero = view.findViewById(R.id.cbPerecedero);
        }
    }
}