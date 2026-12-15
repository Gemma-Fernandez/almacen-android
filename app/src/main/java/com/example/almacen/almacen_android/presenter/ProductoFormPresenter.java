package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.ProductoFormContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.domain.Ubicacion;
import com.example.almacen.almacen_android.model.ProductoFormModel;
import com.example.almacen.almacen_android.view.ProductoFormView;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductoFormPresenter implements ProductoFormContract.Presenter,
        ProductoFormContract.Model.OnAddProductoListener,
        ProductoFormContract.Model.OnModifyProductoListener,
        ProductoFormContract.Model.OnLoadUbicacionesListener,
        ProductoFormContract.Model.OnLoadProveedoresListener {

    private ProductoFormModel model;
    private ProductoFormView view;

    private Integer ubicacionActualId;

    public ProductoFormPresenter(ProductoFormView view) {
        this.view = view;
        this.model = new ProductoFormModel(view.getApplicationContext());
    }

    @Override
    public void addProducto(String sku, String nombre, String precio, String stock, boolean perecedero,
                            Integer ubicacionId, Integer proveedorId) {
        if (!validarDatos(sku, nombre, precio, stock)) {
            return;
        }
        Producto producto = new Producto(sku, nombre, parsearPrecio(precio),
                Integer.parseInt(stock), perecedero, LocalDate.now());
        producto.setUbicacionId(ubicacionId);
        producto.setProveedorId(proveedorId);
        model.addProducto(producto, this);
    }

    @Override
    public void modifyProducto(Producto producto, String sku, String nombre, String precio,
                               String stock, boolean perecedero,
                               Integer ubicacionId, Integer proveedorId) {
        if (!validarDatos(sku, nombre, precio, stock)) {
            return;
        }
        /* Solo cambiamos campos del formulario; el resto (id, fechaAlta,
        ubicacionId, proveedorId) se mantiene como esta */
        producto.setCodigoSKU(sku);
        producto.setNombre(nombre);
        producto.setPrecio(parsearPrecio(precio));
        producto.setStock(Integer.parseInt(stock));
        producto.setPerecedero(perecedero);
        producto.setUbicacionId(ubicacionId);
        producto.setProveedorId(proveedorId);
        model.modifyProducto(producto.getId(), producto, this);
    }

    // Comprueba datos antes de enviarlos a la API
    private boolean validarDatos(String sku, String nombre, String precio, String stock) {
        if (!sku.matches("^PROD-[0-9]{5}$")) {
            view.showMessage(view.getString(R.string.error_sku));
            return false;
        }
        if (nombre.isEmpty()) {
            view.showMessage(view.getString(R.string.error_nombre));
            return false;
        }
        try {
            if (parsearPrecio(precio) < 0.01f) {
                view.showMessage(view.getString(R.string.error_precio));
                return false;
            }
        } catch (NumberFormatException e) {
            view.showMessage(view.getString(R.string.error_precio));
            return false;
        }
        try {
            if (Integer.parseInt(stock) < 0) {
                view.showMessage(view.getString(R.string.error_stock));
                return false;
            }
        } catch (NumberFormatException e) {
            view.showMessage(view.getString(R.string.error_stock));
            return false;
        }
        return true;
    }

    // Acepta "12.5" o "12,5"
    private float parsearPrecio(String precio) {
        return Float.parseFloat(precio.replace(",", "."));
    }
    @Override
    public void loadDesplegables(Integer ubicacionActualId) {
        this.ubicacionActualId = ubicacionActualId;
        model.loadUbicaciones(this);
        model.loadProveedores(this);
    }

    @Override
    public void onAddProductoSuccess(Producto producto) {
        view.productoSaved();
    }

    @Override
    public void onAddProductoError(String message) {
        view.showMessage(message);
    }

    @Override
    public void onModifyProductoSuccess(Producto producto) {
        view.productoSaved();
    }

    @Override
    public void onModifyProductoError(String message) {
        view.showMessage(message);
    }

    @Override
    public void onLoadUbicacionesSuccess(List<Ubicacion> ubicaciones) {
        // Solo las libres, más la que ya tiene el producto
        List<Ubicacion> disponibles = new ArrayList<>();
        for (Ubicacion ubicacion : ubicaciones) {
            boolean libre = !Boolean.TRUE.equals(ubicacion.getOcupada());
            boolean esLaActual = ubicacion.getId().equals(ubicacionActualId);
            if (libre || esLaActual) {
                disponibles.add(ubicacion);
            }
        }
        view.showUbicaciones(disponibles);
    }

    @Override
    public void onLoadUbicacionesError(String message) {
        view.showMessage(message);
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