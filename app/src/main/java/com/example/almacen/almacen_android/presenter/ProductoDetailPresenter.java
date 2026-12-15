package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.contract.ProductoDetailContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.model.ProductoDetailModel;
import com.example.almacen.almacen_android.view.ProductoDetailView;

public class ProductoDetailPresenter implements ProductoDetailContract.Presenter,
        ProductoDetailContract.Model.OnLoadProductoListener,
        ProductoDetailContract.Model.OnDeleteProductoListener {

    private ProductoDetailModel model;
    private ProductoDetailView view;

    public ProductoDetailPresenter(ProductoDetailView view) {
        this.view = view;
        this.model = new ProductoDetailModel(view.getApplicationContext());
    }

    @Override
    public void loadProducto(int id) {
        model.loadProducto(id, this);
    }

    @Override
    public void deleteProducto(int id) {
        model.deleteProducto(id, this);
    }

    @Override
    public void onLoadProductoSuccess(Producto producto) {
        view.showProducto(producto);
    }

    @Override
    public void onLoadProductoError(String message) {
        view.showMessage(message);
    }

    @Override
    public void onDeleteProductoSuccess() {
        view.productoDeleted();
    }

    @Override
    public void onDeleteProductoError(String message) {
        view.showMessage(message);
    }
}