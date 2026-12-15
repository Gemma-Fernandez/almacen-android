package com.example.almacen.almacen_android.model;

import android.content.Context;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.api.AlmacenApi;
import com.example.almacen.almacen_android.api.AlmacenApiInterface;
import com.example.almacen.almacen_android.contract.ProveedorListContract;
import com.example.almacen.almacen_android.domain.Proveedor;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProveedorListModel implements ProveedorListContract.Model {

    private Context context;

    public ProveedorListModel(Context context) {
        this.context = context;
    }

    @Override
    public void loadAllProveedores(OnLoadProveedoresListener listener) {
        AlmacenApiInterface api = AlmacenApi.buildInstance();
        Call<List<Proveedor>> callProveedores = api.getProveedores();
        callProveedores.enqueue(new Callback<List<Proveedor>>() {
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