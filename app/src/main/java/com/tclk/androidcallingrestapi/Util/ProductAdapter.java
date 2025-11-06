package com.tclk.androidcallingrestapi.Util;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.tclk.androidcallingrestapi.Entity.ProductCustome;
import com.tclk.androidcallingrestapi.R;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private final Context context;
    private final List<ProductCustome> products;

    public ProductAdapter(Context context, List<ProductCustome> products) {
        this.context = context;
        this.products = products;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product_custom, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        ProductCustome product = products.get(position);
        holder.tvName.setText(product.getName());
        holder.tvPrice.setText("Price: $" + product.getPrice());
        holder.tvQuantity.setText("Qty: " + product.getQuantity());
        holder.tvCategory.setText("Category: " + product.getCategory());
        holder.tvBrand.setText("Brand: " + product.getBrand());
        holder.tvActive.setText("Active: " + (product.getActive() != null && product.getActive() ? "Yes" : "No"));
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPrice, tvQuantity, tvCategory, tvBrand, tvActive;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvBrand = itemView.findViewById(R.id.tvBrand);
            tvActive = itemView.findViewById(R.id.tvActive);
        }
    }
}
