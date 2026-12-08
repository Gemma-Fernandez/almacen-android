package com.example.almacen.almacen_android.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.IncidenciaFormContract;
import com.example.almacen.almacen_android.domain.Incidencia;
import com.example.almacen.almacen_android.presenter.IncidenciaFormPresenter;
import com.example.almacen.almacen_android.util.Constants;

public class IncidenciaFormView extends AppCompatActivity implements IncidenciaFormContract.View {

    private IncidenciaFormPresenter presenter;
    private Incidencia incidencia;   // null = alta nueva
    private EditText etTitulo;
    private EditText etDescripcion;
    private CheckBox cbUrgente;
    private CheckBox cbResuelta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_incidencia_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);
        cbUrgente = findViewById(R.id.cbUrgente);
        cbResuelta = findViewById(R.id.cbResuelta);

        presenter = new IncidenciaFormPresenter(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        incidencia = (Incidencia) getIntent().getSerializableExtra(Constants.EXTRA_INCIDENCIA);
        if (incidencia != null) {
            setTitle(R.string.title_incidencia_editar);
            rellenarFormulario();
        } else {
            setTitle(R.string.title_incidencia_nueva);
        }
    }

    private void rellenarFormulario() {
        etTitulo.setText(incidencia.getTitulo());
        etDescripcion.setText(incidencia.getDescripcion());
        cbUrgente.setChecked(incidencia.isUrgente());
        cbResuelta.setChecked(incidencia.isResuelta());
    }

    public void guardarIncidencia(View view) {
        String titulo = etTitulo.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        boolean urgente = cbUrgente.isChecked();
        boolean resuelta = cbResuelta.isChecked();

        if (incidencia == null) {
            presenter.addIncidencia(titulo, descripcion, urgente, resuelta);
        } else {
            presenter.modifyIncidencia(incidencia, titulo, descripcion, urgente, resuelta);
        }
    }

    // Menú: la papelera solo se muestra al editar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_incidencia_form, menu);
        menu.findItem(R.id.menu_eliminar).setVisible(incidencia != null);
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
                .setPositiveButton(R.string.dialog_si, (dialog, which) -> presenter.deleteIncidencia(incidencia))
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
    public void incidenciaSaved() {
        Toast.makeText(this, R.string.incidencia_guardada, Toast.LENGTH_SHORT).show();
        finish();
    }
    @Override
    public void incidenciaDeleted() {
        Toast.makeText(this, R.string.incidencia_eliminada, Toast.LENGTH_SHORT).show();
        finish();
    }
}