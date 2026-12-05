package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Producto;

public interface ProductoFormContract {

    interface Model {
        interface OnAddProductoListener {
            void onAddProductoSuccess(Producto producto);
            void onAddProductoError(String message);
        }

        interface OnModifyProductoListener {
            void onModifyProductoSuccess(Producto producto);
            void onModifyProductoError(String message);
        }

        void addProducto(Producto producto, OnAddProductoListener listener);
        void modifyProducto(int id, Producto producto, OnModifyProductoListener listener);
    }

    interface View {
        void showMessage(String message);
        void productoSaved();
    }

    interface Presenter {
        void addProducto(String sku, String nombre, String precio, String stock, boolean perecedero);
        void modifyProducto(Producto producto, String sku, String nombre, String precio,
                            String stock, boolean perecedero);
    }
}
