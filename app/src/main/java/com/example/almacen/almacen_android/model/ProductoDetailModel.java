package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProductoDetailContract;
import com.example.almacen.almacen_android.domain.Producto;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductoDetailModel implements ProductoDetailContract.Model {

    private Context context;

    public ProductoDetailModel(Context context) {
        this.context = context;
    }

    @Override
    public void loadProducto(int id, OnLoadProductoListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<Producto> callProducto = api.getProducto(id);
        callProducto.enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listener.onLoadProductoSuccess(response.body());
                } else {
                    listener.onLoadProductoError(context.getString(R.string.error_cargar_producto));
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                listener.onLoadProductoError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }

    @Override
    public void deleteProducto(int id, OnDeleteProductoListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<Void> callDelete = api.deleteProducto(id);
        callDelete.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteProductoSuccess();
                } else {
                    listener.onDeleteProductoError(context.getString(R.string.error_eliminar_producto));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteProductoError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }
}