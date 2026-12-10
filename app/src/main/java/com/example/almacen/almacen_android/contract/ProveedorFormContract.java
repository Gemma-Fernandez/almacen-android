package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Proveedor;

public interface ProveedorFormContract {

    interface Model {
        interface OnAddProveedorListener {
            void onAddProveedorSuccess(Proveedor proveedor);
            void onAddProveedorError(String message);
        }

        interface OnModifyProveedorListener {
            void onModifyProveedorSuccess(Proveedor proveedor);
            void onModifyProveedorError(String message);
        }

        interface OnDeleteProveedorListener {
            void onDeleteProveedorSuccess();
            void onDeleteProveedorError(String message);
        }

        void addProveedor(Proveedor proveedor, OnAddProveedorListener listener);
        void modifyProveedor(int id, Proveedor proveedor, OnModifyProveedorListener listener);
        void deleteProveedor(int id, OnDeleteProveedorListener listener);
    }

    interface View {
        void showMessage(String message);
        void proveedorSaved();
        void proveedorDeleted();
    }

    interface Presenter {
        void addProveedor(String cif, String nombreEmpresa, String telefono, float evaluacion,
                          boolean activo, String direccion, Double latitud, Double longitud);
        void modifyProveedor(Proveedor proveedor, String cif, String nombreEmpresa, String telefono,
                             float evaluacion, boolean activo,
                             String direccion, Double latitud, Double longitud);
        void deleteProveedor(int id);
    }
}