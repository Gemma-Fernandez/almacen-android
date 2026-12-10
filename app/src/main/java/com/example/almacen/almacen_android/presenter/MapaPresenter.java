package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.MapaContract;
import com.example.almacen.almacen_android.contract.ProveedorListContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.model.ProveedorListModel;
import com.example.almacen.almacen_android.view.MapaView;

import java.util.ArrayList;
import java.util.List;

public class MapaPresenter implements MapaContract.Presenter,
        ProveedorListContract.Model.OnLoadProveedoresListener {

    private ProveedorListModel model;   // Reutilizamos el Model del listado
    private MapaView view;

    public MapaPresenter(MapaView view) {
        this.view = view;
        this.model = new ProveedorListModel(view.getApplicationContext());
    }

    @Override
    public void loadProveedores() {
        model.loadAllProveedores(this);
    }

    @Override
    public void onLoadProveedoresSuccess(List<Proveedor> proveedores) {
        // Solo se pueden ver si tienen coordenadas
        List<Proveedor> conUbicacion = new ArrayList<>();
        for (Proveedor proveedor : proveedores) {
            if (proveedor.getLatitud() != null && proveedor.getLongitud() != null) {
                conUbicacion.add(proveedor);
            }
        }

        if (conUbicacion.isEmpty()) {
            view.showMessage(view.getString(R.string.sin_proveedores_mapa));
        }
        view.showProveedoresEnMapa(conUbicacion);
    }

    @Override
    public void onLoadProveedoresError(String message) {
        view.showMessage(message);
    }
}