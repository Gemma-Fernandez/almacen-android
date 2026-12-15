package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Proveedor;

import java.util.List;

public interface ProveedorListContract {

    interface Model {
        interface OnLoadProveedoresListener {
            void onLoadProveedoresSuccess(List<Proveedor> proveedores);
            void onLoadProveedoresError(String message);
        }

        void loadAllProveedores(OnLoadProveedoresListener listener);
    }

    interface View {
        void showProveedores(List<Proveedor> proveedores);
        void showMessage(String message);
    }

    interface Presenter {
        void loadAllProveedores();
    }
}