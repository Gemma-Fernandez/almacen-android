package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProductoFormContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.domain.Ubicacion;

import java.util.List;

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
                } else if (response.code() == 409) {
                    listener.onAddProductoError(context.getString(R.string.error_ubicacion_ocupada));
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
                } else if (response.code() == 409) {
                    listener.onModifyProductoError(context.getString(R.string.error_ubicacion_ocupada));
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
    @Override
    public void loadUbicaciones(OnLoadUbicacionesListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        api.getUbicaciones().enqueue(new Callback<List<Ubicacion>>() {
            @Override
            public void onResponse(Call<List<Ubicacion>> call, Response<List<Ubicacion>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listener.onLoadUbicacionesSuccess(response.body());
                } else {
                    listener.onLoadUbicacionesError(context.getString(R.string.error_cargar_ubicaciones));
                }
            }

            @Override
            public void onFailure(Call<List<Ubicacion>> call, Throwable t) {
                listener.onLoadUbicacionesError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }

    @Override
    public void loadProveedores(OnLoadProveedoresListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        api.getProveedores().enqueue(new Callback<List<Proveedor>>() {
            @Override
            public void onResponse(Call<List<Proveedor>> call, Response<List<Proveedor>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listener.onLoadProveedoresSuccess(response.body());
                } else {
                    listener.onLoadProveedoresError(context.getString(R.string.error_cargar_proveedores));
                }
            }

            @Override
            public void onFailure(Call<List<Proveedor>> call, Throwable t) {
                listener.onLoadProveedoresError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }
}