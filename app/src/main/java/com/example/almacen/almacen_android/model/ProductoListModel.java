package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProductoListContract;
import com.example.almacen.almacen_android.domain.Producto;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductoListModel implements ProductoListContract.Model {

    private Context context;

    public ProductoListModel(Context context) {
        this.context = context;
    }

    @Override
    public void loadAllProductos(OnLoadProductosListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<List<Producto>> callProductos = api.getProductos();
        callProductos.enqueue(new Callback<List<Producto>>() {
            @Override
            public void onResponse(Call<List<Producto>> call, Response<List<Producto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listener.onLoadProductosSuccess(response.body());
                } else {
                    listener.onLoadProductosError(context.getString(R.string.error_cargar_productos));
                }
            }

            @Override
            public void onFailure(Call<List<Producto>> call, Throwable t) {
                listener.onLoadProductosError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }
}