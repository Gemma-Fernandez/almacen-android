package com.example.almacen.almacen_android.contract;

import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.domain.Ubicacion;

import java.util.List;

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

        // NUEVO
        interface OnLoadUbicacionesListener {
            void onLoadUbicacionesSuccess(List<Ubicacion> ubicaciones);
            void onLoadUbicacionesError(String message);
        }

        // NUEVO
        interface OnLoadProveedoresListener {
            void onLoadProveedoresSuccess(List<Proveedor> proveedores);
            void onLoadProveedoresError(String message);
        }

        void addProducto(Producto producto, OnAddProductoListener listener);
        void modifyProducto(int id, Producto producto, OnModifyProductoListener listener);
        void loadUbicaciones(OnLoadUbicacionesListener listener);     // NUEVO
        void loadProveedores(OnLoadProveedoresListener listener);     // NUEVO
    }

    interface View {
        void showMessage(String message);
        void productoSaved();
        void showUbicaciones(List<Ubicacion> ubicaciones);            // NUEVO
        void showProveedores(List<Proveedor> proveedores);            // NUEVO
    }

    interface Presenter {
        void loadDesplegables(Integer ubicacionActualId);                                      // NUEVO
        void addProducto(String sku, String nombre, String precio, String stock, boolean perecedero,
                         Integer ubicacionId, Integer proveedorId);   // + 2 parámetros
        void modifyProducto(Producto producto, String sku, String nombre, String precio,
                            String stock, boolean perecedero,
                            Integer ubicacionId, Integer proveedorId); // + 2 parámetros
    }
}