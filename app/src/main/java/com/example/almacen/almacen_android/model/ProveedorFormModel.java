package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProveedorFormContract;
import com.example.almacen.almacen_android.domain.Proveedor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProveedorFormModel implements ProveedorFormContract.Model {

    private Context context;

    public ProveedorFormModel(Context context) {
        this.context = context;
    }

    @Override
    public void addProveedor(Proveedor proveedor, OnAddProveedorListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        api.addProveedor(proveedor).enqueue(new Callback<Proveedor>() {
            @Override
            public void onResponse(Call<Proveedor> call, Response<Proveedor> response) {
                if (response.isSuccessful()) {
                    listener.onAddProveedorSuccess(response.body());
                } else {
                    listener.onAddProveedorError(context.getString(R.string.error_guardar_proveedor));
                }
            }

            @Override
            public void onFailure(Call<Proveedor> call, Throwable t) {
                listener.onAddProveedorError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }

    @Override
    public void modifyProveedor(int id, Proveedor proveedor, OnModifyProveedorListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        api.modifyProveedor(id, proveedor).enqueue(new Callback<Proveedor>() {
            @Override
            public void onResponse(Call<Proveedor> call, Response<Proveedor> response) {
                if (response.isSuccessful()) {
                    listener.onModifyProveedorSuccess(response.body());
                } else {
                    listener.onModifyProveedorError(context.getString(R.string.error_guardar_proveedor));
                }
            }

            @Override
            public void onFailure(Call<Proveedor> call, Throwable t) {
                listener.onModifyProveedorError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }

    @Override
    public void deleteProveedor(int id, OnDeleteProveedorListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        api.deleteProveedor(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    listener.onDeleteProveedorSuccess();
                } else {
                    listener.onDeleteProveedorError(context.getString(R.string.error_eliminar_proveedor));
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                listener.onDeleteProveedorError(context.getString(R.string.error_conexion));
                t.printStackTrace();
            }
        });
    }
}