package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.contract.ProductoListContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.model.ProductoListModel;
import com.example.almacen.almacen_android.view.ProductoListView;

import java.util.List;

public class ProductoListPresenter implements ProductoListContract.Presenter,
        ProductoListContract.Model.OnLoadProductosListener {

    private ProductoListModel model;
    private ProductoListView view;

    public ProductoListPresenter(ProductoListView view) {
        this.view = view;
        this.model = new ProductoListModel(view.getApplicationContext());
    }

    @Override
    public void loadAllProductos() {
        model.loadAllProductos(this);
    }

    @Override
    public void onLoadProductosSuccess(List<Producto> productos) {
        view.showProductos(productos);
    }

    @Override
    public void onLoadProductosError(String message) {
        view.showMessage(message);
    }
}