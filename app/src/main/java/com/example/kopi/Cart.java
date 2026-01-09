package com.example.kopi;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Cart extends AppCompatActivity {

    RecyclerView rvCart;
    TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rvCart = findViewById(R.id.rvCart);
        tvEmpty = findViewById(R.id.tvEmpty);

        List<CoffeeModel> cartList = CartManager.getCart();

        if (cartList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvCart.setVisibility(View.VISIBLE);

            CartAdapter adapter = new CartAdapter(this, cartList);
            rvCart.setLayoutManager(new LinearLayoutManager(this));
            rvCart.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<CoffeeModel> cartList = CartManager.getCart();

        if (cartList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvCart.setVisibility(View.VISIBLE);
            rvCart.getAdapter().notifyDataSetChanged();
        }
    }
}
