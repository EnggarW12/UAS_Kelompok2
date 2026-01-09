package com.example.kopi;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Dashboard extends AppCompatActivity {

    RecyclerView rvCoffee, rvCategory;
    CoffeeAdapter coffeeAdapter;
    CategoryAdapter categoryAdapter;

    List<CoffeeModel> allCoffeeList;
    List<CategoryModel> categoryList;

    EditText etSearch;
    LinearLayout navlist, navCart, navOrder, navProfile;
    TextView txtUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);


        rvCoffee = findViewById(R.id.rvCoffee);
        rvCategory = findViewById(R.id.rvCategory);
        etSearch = findViewById(R.id.etSearch);
        navlist = findViewById(R.id.navlist);
        navCart = findViewById(R.id.navCart);
        navOrder = findViewById(R.id.navOrder);
        navProfile = findViewById(R.id.navProfile);
        txtUsername = findViewById(R.id.txtUsername);

        //  AMBIL NAMA USER
        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            txtUsername.setText("Hi, " + username + " ☕");
        }


        navlist.setOnClickListener(v -> {
            Intent intent = new Intent(Dashboard.this, list.class);
            startActivity(intent);
        });

        navCart.setOnClickListener(v -> {
            Intent intent = new Intent(Dashboard.this, Cart.class);
            startActivity(intent);
        });

        navOrder.setOnClickListener(v ->
                Toast.makeText(this, "Order diklik", Toast.LENGTH_SHORT).show()
        );

        navProfile.setOnClickListener(v ->
                Toast.makeText(this, "Profile diklik", Toast.LENGTH_SHORT).show()
        );

        setupCoffee();
        setupCategory();
        setupSearch();
    }

    private void setupCoffee() {
        allCoffeeList = new ArrayList<>();

        allCoffeeList.add(new CoffeeModel(
                R.drawable.cappuccino,
                "Cappuccino",
                "Espresso, Milk & Foam",
                "Rp 25.000",
                "Cappuccino"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.mocha,
                "Mocha",
                "Chocolate, Milk",
                "Rp 27.000",
                "Mocha"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.americano,
                "Americano",
                "Espresso, Hot Water",
                "Rp 24.000",
                "Americano"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.espresso,
                "Espresso",
                "Espresso one shot",
                "Rp 25.000",
                "Espresso"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.butterscotchicedcoffee,
                "Butterscotch Iced Coffee",
                "Butterscotch, Milk, Ice",
                "Rp 30.000",
                "Butterscotch"
        ));

        allCoffeeList.add(new CoffeeModel(
                R.drawable.brownsugaricedcoffee,
                "Brown Sugar Iced Coffee",
                "Brown Sugar, Milk, Ice",
                "Rp 28.000",
                "Brown Sugar"
        ));

        coffeeAdapter = new CoffeeAdapter(this, allCoffeeList);
        rvCoffee.setLayoutManager(new GridLayoutManager(this, 2));
        rvCoffee.setAdapter(coffeeAdapter);
    }

    //  CATEGORY
    private void setupCategory() {
        categoryList = new ArrayList<>();
        categoryList.add(new CategoryModel("All", true));
        categoryList.add(new CategoryModel("Cappuccino", false));
        categoryList.add(new CategoryModel("Mocha", false));
        categoryList.add(new CategoryModel("Americano", false));
        categoryList.add(new CategoryModel("Espresso", false));
        categoryList.add(new CategoryModel("Butterscotch Iced Coffee", false));
        categoryList.add(new CategoryModel("Brown Sugar Iced Coffee", false));

        categoryAdapter = new CategoryAdapter(categoryList, this::filterByCategory);

        rvCategory.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        rvCategory.setAdapter(categoryAdapter);
    }

    private void filterByCategory(String category) {
        if (category.equals("All")) {
            coffeeAdapter.setFilteredList(allCoffeeList);
            return;
        }

        List<CoffeeModel> filtered = new ArrayList<>();
        for (CoffeeModel coffee : allCoffeeList) {
            if (coffee.getName().equalsIgnoreCase(category)) {
                filtered.add(coffee);
            }
        }

        coffeeAdapter.setFilteredList(filtered);
    }

    //  SEARCH
    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterByName(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterByName(String keyword) {
        List<CoffeeModel> filtered = new ArrayList<>();

        for (CoffeeModel coffee : allCoffeeList) {
            if (coffee.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                filtered.add(coffee);
            }
        }

        coffeeAdapter.setFilteredList(filtered);
    }
}
