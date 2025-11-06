package com.tclk.androidcallingrestapi;



import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.tclk.androidcallingrestapi.Entity.ProductCustome;
import com.tclk.androidcallingrestapi.config.ApiClient;
import com.tclk.androidcallingrestapi.config.ProductApiService;

import java.util.List;

import retrofit2.*;


public class MainActivity extends AppCompatActivity {
    private ProductApiService apiService;

    Button pdListBtn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {




        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        pdListBtn = findViewById(R.id.pdListBtn);

        pdListBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {



                Intent intent = new Intent(MainActivity.this, ProductListActivity.class);
                startActivity(intent);
            }
        });


        apiService = ApiClient.getClient().create(ProductApiService.class);
        loadProducts();

        addNewProduct();
    }

    private void loadProducts() {
        apiService.getAllProducts().enqueue(new Callback<List<ProductCustome>>() {
            @Override
            public void onResponse(retrofit2.Call<List<ProductCustome>> call, Response<List<ProductCustome>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    for (ProductCustome product : response.body()) {
                        Log.d("PRODUCT", "Name: " + product.getName() + ", Price: " + product.getPrice());
                        System.out.println("..........List...........");
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Failed to fetch products ❌", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(retrofit2.Call<List<ProductCustome>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                System.out.println("...............Error...........");
            }

        });
    }

    private void addNewProduct() {
        ProductCustome newProduct = new ProductCustome();
        newProduct.setName("Laptop");
        newProduct.setDescription("High-end gaming laptop");
        newProduct.setPrice(1200.0f);
        newProduct.setQuantity(5);
        newProduct.setCategory("Electronics");
        newProduct.setBrand("ASUS");
        newProduct.setActive(true);

        apiService.addProduct(newProduct).enqueue(new Callback<ProductCustome>() {
            @Override
            public void onResponse(Call<ProductCustome> call, Response<ProductCustome> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(MainActivity.this, "Product Added ✅", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Failed to Add Product ❌", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProductCustome> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });}}