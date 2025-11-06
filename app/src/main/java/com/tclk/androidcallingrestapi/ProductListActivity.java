package com.tclk.androidcallingrestapi;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tclk.androidcallingrestapi.Entity.ProductCustome;
import com.tclk.androidcallingrestapi.Util.ProductAdapter;
import com.tclk.androidcallingrestapi.config.ApiClient;
import com.tclk.androidcallingrestapi.config.ProductApiService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fab = findViewById(R.id.floatingActionButton);
        recyclerView = findViewById(R.id.recyclerViewCustom);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ProductApiService api = ApiClient.getClient().create(ProductApiService.class);
        api.getAllProducts().enqueue(new Callback<List<ProductCustome>>() {
            @Override
            public void onResponse(Call<List<ProductCustome>> call, Response<List<ProductCustome>> response) {
                if (response.isSuccessful() && response.body() != null){
                    ProductAdapter adapter = new ProductAdapter(ProductListActivity.this,response.body());
                    recyclerView.setAdapter(adapter);
                }else {
                    Toast.makeText(ProductListActivity.this,"No data found",Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<ProductCustome>> call, Throwable t) {

            }
        });
    }
}