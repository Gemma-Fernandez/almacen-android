package com.example.almacen.almacen_android.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.almacen.almacen_android.R;
import com.example.almacen.almacen_android.contract.ProductoDetailContract;
import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.presenter.ProductoDetailPresenter;
import com.example.almacen.almacen_android.util.Constants;

import java.time.format.DateTimeFormatter;

public class ProductoDetailView extends AppCompatActivity implements ProductoDetailContract.View {

    private ProductoDetailPresenter presenter;
    private int productoId;
    private TextView tvNombre;
    private TextView tvSku;
    private TextView tvPrecio;
    private TextView tvStock;
    private TextView tvFechaAlta;
    private CheckBox cbPerecedero;

    private Producto producto;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_producto_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvNombre = findViewById(R.id.tvNombre);
        tvSku = findViewById(R.id.tvSku);
        tvPrecio = findViewById(R.id.tvPrecio);
        tvStock = findViewById(R.id.tvStock);
        tvFechaAlta = findViewById(R.id.tvFechaAlta);
        cbPerecedero = findViewById(R.id.cbPerecedero);

        // Recoge el id del producto que nos envía la lista
        productoId = getIntent().getIntExtra(Constants.EXTRA_PRODUCTO_ID, -1);

        presenter = new ProductoDetailPresenter(this);
    }
    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadProducto(productoId);
    }

    //  Menú de la ActionBar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_producto_detail, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_editar) {
            if (producto != null) {
                Intent intent = new Intent(this, ProductoFormView.class);
                intent.putExtra(Constants.EXTRA_PRODUCTO, producto);
                startActivity(intent);
            }
            return true;
        } else if (item.getItemId() == R.id.menu_eliminar) {
            confirmarEliminar();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void confirmarEliminar() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(R.string.dialog_esta_seguro)
                .setPositiveButton(R.string.dialog_si, (dialog, which) -> presenter.deleteProducto(productoId))
                .setNegativeButton(R.string.dialog_no, (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }

    // Métodos del contrato
    @Override
    public void showProducto(Producto producto) {
        this.producto = producto;
        tvNombre.setText(producto.getNombre());
        tvSku.setText(getString(R.string.detalle_sku, producto.getCodigoSKU()));
        tvPrecio.setText(getString(R.string.detalle_precio, producto.getPrecio()));
        tvStock.setText(getString(R.string.detalle_stock, producto.getStock()));

        String fecha = "-";
        if (producto.getFechaAlta() != null) {
            fecha = producto.getFechaAlta().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        tvFechaAlta.setText(getString(R.string.detalle_fecha_alta, fecha));

        cbPerecedero.setChecked(Boolean.TRUE.equals(producto.getPerecedero()));
    }

    @Override
    public void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void productoDeleted() {
        Toast.makeText(this, R.string.producto_eliminado, Toast.LENGTH_SHORT).show();
        finish();
    }
}