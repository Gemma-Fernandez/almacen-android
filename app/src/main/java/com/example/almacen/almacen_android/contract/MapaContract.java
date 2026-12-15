package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Proveedor;

import java.util.List;

public interface MapaContract {

    interface View {
        void showProveedoresEnMapa(List<Proveedor> proveedores);
        void showMessage(String message);
    }

    interface Presenter {
        void loadProveedores();
    }
}