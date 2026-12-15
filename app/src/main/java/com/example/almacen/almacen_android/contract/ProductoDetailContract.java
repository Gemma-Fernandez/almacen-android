package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Producto;

public interface ProductoDetailContract {

    interface Model {
        interface OnLoadProductoListener {
            void onLoadProductoSuccess(Producto producto);
            void onLoadProductoError(String message);
        }

        interface OnDeleteProductoListener {
            void onDeleteProductoSuccess();
            void onDeleteProductoError(String message);
        }

        void loadProducto(int id, OnLoadProductoListener listener);
        void deleteProducto(int id, OnDeleteProductoListener listener);
    }

    interface View {
        void showProducto(Producto producto);
        void showMessage(String message);
        void productoDeleted();
    }

    interface Presenter {
        void loadProducto(int id);
        void deleteProducto(int id);
    }
}
