package com.example.almacen.almacen_android.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.ProductoFormContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.presenter.ProductoFormPresenter;
import com.example.almacen.almacen_android.util.Constants;

public class ProductoFormView extends AppCompatActivity implements ProductoFormContract.View {

    private ProductoFormPresenter presenter;
    private Producto producto;   // null = alta nueva; con datos = edición

    private EditText etSku;
    private EditText etNombre;
    private EditText etPrecio;
    private EditText etStock;
    private CheckBox cbPerecedero;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_producto_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etSku = findViewById(R.id.etSku);
        etNombre = findViewById(R.id.etNombre);
        etPrecio = findViewById(R.id.etPrecio);
        etStock = findViewById(R.id.etStock);
        cbPerecedero = findViewById(R.id.cbPerecedero);

        presenter = new ProductoFormPresenter(this);

        // Flecha "atrás" en ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Si envian un producto, entonces editamos
        producto = (Producto) getIntent().getSerializableExtra(Constants.EXTRA_PRODUCTO);
        if (producto != null) {
            setTitle(R.string.title_producto_editar);
            rellenarFormulario();
        } else {
            setTitle(R.string.title_producto_nuevo);
        }
    }

    private void rellenarFormulario() {
        etSku.setText(producto.getCodigoSKU());
        etNombre.setText(producto.getNombre());
        if (producto.getPrecio() != null) {
            etPrecio.setText(String.valueOf(producto.getPrecio()));
        }
        if (producto.getStock() != null) {
            etStock.setText(String.valueOf(producto.getStock()));
        }
        cbPerecedero.setChecked(Boolean.TRUE.equals(producto.getPerecedero()));
    }

    //ejecuta al pulsar botón Guardar
    public void guardarProducto(View view) {
        String sku = etSku.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String precio = etPrecio.getText().toString().trim();
        String stock = etStock.getText().toString().trim();
        boolean perecedero = cbPerecedero.isChecked();

        if (producto == null) {
            presenter.addProducto(sku, nombre, precio, stock, perecedero);
        } else {
            presenter.modifyProducto(producto, sku, nombre, precio, stock, perecedero);
        }
    }

    // flecha "atrás", cerramos el formulario
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void productoSaved() {
        Toast.makeText(this, R.string.producto_guardado, Toast.LENGTH_SHORT).show();
        finish();
    }
    }
