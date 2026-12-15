package com.example.almacen.almacen_android.presenter;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.ProveedorFormContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.model.ProveedorFormModel;
import com.example.almacen.almacen_android.view.ProveedorFormView;

import java.time.LocalDate;

public class ProveedorFormPresenter implements ProveedorFormContract.Presenter,
        ProveedorFormContract.Model.OnAddProveedorListener,
        ProveedorFormContract.Model.OnModifyProveedorListener,
        ProveedorFormContract.Model.OnDeleteProveedorListener {

    private ProveedorFormModel model;
    private ProveedorFormView view;

    public ProveedorFormPresenter(ProveedorFormView view) {
        this.view = view;
        this.model = new ProveedorFormModel(view.getApplicationContext());
    }

    @Override
    public void addProveedor(String cif, String nombreEmpresa, String telefono, float evaluacion,
                             boolean activo, String direccion, Double latitud, Double longitud) {
        if (!validarDatos(cif, nombreEmpresa, telefono)) {
            return;
        }
        Proveedor proveedor = new Proveedor(cif, nombreEmpresa, parsearTelefono(telefono),
                evaluacion, activo, LocalDate.now());
        proveedor.setDireccion(direccion.isEmpty() ? null : direccion);
        proveedor.setLatitud(latitud);
        proveedor.setLongitud(longitud);
        model.addProveedor(proveedor, this);
    }
    @Override
    public void modifyProveedor(Proveedor proveedor, String cif, String nombreEmpresa, String telefono,
                                float evaluacion, boolean activo,
                                String direccion, Double latitud, Double longitud) {
        if (!validarDatos(cif, nombreEmpresa, telefono)) {
            return;
        }
        proveedor.setCif(cif);
        proveedor.setNombreEmpresa(nombreEmpresa);
        proveedor.setTelefono(parsearTelefono(telefono));
        proveedor.setEvaluacionCalidad(evaluacion);
        proveedor.setActivo(activo);
        proveedor.setDireccion(direccion.isEmpty() ? null : direccion);
        proveedor.setLatitud(latitud);
        proveedor.setLongitud(longitud);
        model.modifyProveedor(proveedor.getId(), proveedor, this);
    }

    @Override
    public void deleteProveedor(int id) {
        model.deleteProveedor(id, this);
    }

    private boolean validarDatos(String cif, String nombreEmpresa, String telefono) {
        if (!cif.matches("^[A-Z][0-9]{8}$")) {
            view.showMessage(view.getString(R.string.error_cif));
            return false;
        }
        if (nombreEmpresa.isEmpty()) {
            view.showMessage(view.getString(R.string.error_nombre_empresa));
            return false;
        }
        // El teléfono es opcional: solo se comprueba si se ha escrito algo
        if (!telefono.isEmpty() && !telefono.matches("^[0-9]{9}$")) {
            view.showMessage(view.getString(R.string.error_telefono));
            return false;
        }
        return true;
    }

    // Si el teléfono está vacío, se envía null (no se guarda)
    private Integer parsearTelefono(String telefono) {
        return telefono.isEmpty() ? null : Integer.valueOf(telefono);
    }

    @Override
    public void onAddProveedorSuccess(Proveedor proveedor) {
        view.proveedorSaved();
    }

    @Override
    public void onAddProveedorError(String message) {
        view.showMessage(message);
    }

    @Override
    public void onModifyProveedorSuccess(Proveedor proveedor) {
        view.proveedorSaved();
    }

    @Override
    public void onModifyProveedorError(String message) {
        view.showMessage(message);
    }

    @Override
    public void onDeleteProveedorSuccess() {
        view.proveedorDeleted();
    }

    @Override
    public void onDeleteProveedorError(String message) {
        view.showMessage(message);
    }
}