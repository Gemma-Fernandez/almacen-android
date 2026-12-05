package com.example.almacen.almacen_android.api;

import com.example.almacen.almacen_android.domain.Producto;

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
}