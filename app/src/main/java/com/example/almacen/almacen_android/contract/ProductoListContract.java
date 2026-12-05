package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Producto;

import java.util.List;

public interface ProductoListContract {

    interface Model {
        interface OnLoadProductosListener {
            void onLoadProductosSuccess(List<Producto> productos);
            void onLoadProductosError(String message);
        }

        void loadAllProductos(OnLoadProductosListener listener);
    }

    interface View {
        void showProductos(List<Producto> productos);
        void showMessage(String message);
    }

    interface Presenter {
        void loadAllProductos();
    }
}
