package com.tclk.androidcallingrestapi.config;

import com.tclk.androidcallingrestapi.Entity.ProductCustome;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ProductApiService {

    @GET("products")
    Call<List<ProductCustome>> getAllProducts();

    @POST("products")
    Call<ProductCustome> addProduct(@Body ProductCustome product);
}
