package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.contract.ProveedorListContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.model.ProveedorListModel;
import com.example.almacen.almacen_android.view.ProveedorListView;

import java.util.List;

public class ProveedorListPresenter implements ProveedorListContract.Presenter,
        ProveedorListContract.Model.OnLoadProveedoresListener {

    private ProveedorListModel model;
    private ProveedorListView view;

    public ProveedorListPresenter(ProveedorListView view) {
        this.view = view;
        this.model = new ProveedorListModel(view.getApplicationContext());
    }

    @Override
    public void loadAllProveedores() {
        model.loadAllProveedores(this);
    }

    @Override
    public void onLoadProveedoresSuccess(List<Proveedor> proveedores) {
        view.showProveedores(proveedores);
    }

    @Override
    public void onLoadProveedoresError(String message) {
        view.showMessage(message);
    }
}