package com.example.almacen.almacen_android.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.ProveedorFormContract;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.presenter.ProveedorFormPresenter;
import com.example.almacen.almacen_android.util.Constants;

public class ProveedorFormView extends AppCompatActivity implements ProveedorFormContract.View {

    private ProveedorFormPresenter presenter;
    private Proveedor proveedor;   // null = alta nueva; con datos = edición

    private EditText etCif;
    private EditText etNombreEmpresa;
    private EditText etTelefono;
    private RatingBar rbEvaluacion;
    private CheckBox cbActivo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proveedor_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etCif = findViewById(R.id.etCif);
        etNombreEmpresa = findViewById(R.id.etNombreEmpresa);
        etTelefono = findViewById(R.id.etTelefono);
        rbEvaluacion = findViewById(R.id.rbEvaluacion);
        cbActivo = findViewById(R.id.cbActivo);

        presenter = new ProveedorFormPresenter(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        proveedor = (Proveedor) getIntent().getSerializableExtra(Constants.EXTRA_PROVEEDOR);
        if (proveedor != null) {
            setTitle(R.string.title_proveedor_editar);
            rellenarFormulario();
        } else {
            setTitle(R.string.title_proveedor_nuevo);
        }
    }

    private void rellenarFormulario() {
        etCif.setText(proveedor.getCif());
        etNombreEmpresa.setText(proveedor.getNombreEmpresa());
        if (proveedor.getTelefono() != null) {
            etTelefono.setText(String.valueOf(proveedor.getTelefono()));
        }
        rbEvaluacion.setRating(
                proveedor.getEvaluacionCalidad() != null ? proveedor.getEvaluacionCalidad() : 0f);
        cbActivo.setChecked(Boolean.TRUE.equals(proveedor.getActivo()));
    }

    public void guardarProveedor(View view) {
        String cif = etCif.getText().toString().trim();
        String nombreEmpresa = etNombreEmpresa.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        float evaluacion = rbEvaluacion.getRating();
        boolean activo = cbActivo.isChecked();

        if (proveedor == null) {
            presenter.addProveedor(cif, nombreEmpresa, telefono, evaluacion, activo);
        } else {
            presenter.modifyProveedor(proveedor, cif, nombreEmpresa, telefono, evaluacion, activo);
        }
    }

    // Menú: papelera solo se muestra al editar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_proveedor_form, menu);
        menu.findItem(R.id.menu_eliminar).setVisible(proveedor != null);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_eliminar) {
            confirmarEliminar();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void confirmarEliminar() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(R.string.dialog_esta_seguro)
                .setPositiveButton(R.string.dialog_si, (dialog, which) -> presenter.deleteProveedor(proveedor.getId()))
                .setNegativeButton(R.string.dialog_no, (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // Métodos del contrato
    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void proveedorSaved() {
        Toast.makeText(this, R.string.proveedor_guardado, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void proveedorDeleted() {
        Toast.makeText(this, R.string.proveedor_eliminado, Toast.LENGTH_SHORT).show();
        finish();
    }
}
