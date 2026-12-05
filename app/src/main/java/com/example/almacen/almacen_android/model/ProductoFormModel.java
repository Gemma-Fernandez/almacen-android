package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProductoFormContract;
import com.example.almacen.almacen_android.domain.Producto;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductoFormModel implements ProductoFormContract.Model {

    private Context context;

    public ProductoFormModel(Context context) {
        this.context = context;
    }

    @Override
    public void addProducto(Producto producto, OnAddProductoListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<Producto> callAdd = api.addProducto(producto);
        callAdd.enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful()) {
                    listener.onAddProductoSuccess(response.body());
                } else {
                    listener.onAddProductoError(context.getString(R.string.error_guardar_producto));
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                listener.onAddProductoError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }

    @Override
    public void modifyProducto(int id, Producto producto, OnModifyProductoListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<Producto> callModify = api.modifyProducto(id, producto);
        callModify.enqueue(new Callback<Producto>() {
            @Override
            public void onResponse(Call<Producto> call, Response<Producto> response) {
                if (response.isSuccessful()) {
                    listener.onModifyProductoSuccess(response.body());
                } else {
                    listener.onModifyProductoError(context.getString(R.string.error_guardar_producto));
                }
            }

            @Override
            public void onFailure(Call<Producto> call, Throwable t) {
                listener.onModifyProductoError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }
}