package com.example.almacen.almacen_android.api;

import com.example.almacen.almacen_android.domain.Producto;
import com.example.almacen.almacen_android.domain.Proveedor;
import com.example.almacen.almacen_android.domain.Ubicacion;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AlmacenApiInterface {

    // PRODUCTOS
    @GET("productos")
    Call<List<Producto>> getProductos();

    @GET("productos/{id}")
    Call<Producto> getProducto(@Path("id") int id);

    @POST("productos")
    Call<Producto> addProducto(@Body Producto producto);

    @PUT("productos/{id}")
    Call<Producto> modifyProducto(@Path("id") int id, @Body Producto producto);

    @DELETE("productos/{id}")
    Call<Void> deleteProducto(@Path("id") int id);


    // PROVEEDORES
    @GET("proveedores")
    Call<List<Proveedor>> getProveedores();

    @POST("proveedores")
    Call<Proveedor> addProveedor(@Body Proveedor proveedor);

    @PUT("proveedores/{id}")
    Call<Proveedor> modifyProveedor(@Path("id") int id, @Body Proveedor proveedor);

    @DELETE("proveedores/{id}")
    Call<Void> deleteProveedor(@Path("id") int id);

    // UBICACIONES
    @GET("ubicaciones")
    Call<List<Ubicacion>> getUbicaciones();
}