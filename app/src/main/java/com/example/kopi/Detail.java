package com.example.kopi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class Detail extends AppCompatActivity {

    ImageView btnBack, btnPlus, btnMinus, imgCoffee;
    TextView txtName, txtPrice, txtQty, txtDesc, txtRating;
    CardView cardSmall, cardMedium, cardLarge;
    Button btnAddToCart;

    int qty = 1;
    int basePrice = 0;
    int sizePrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail);

        btnBack = findViewById(R.id.btnBack);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        imgCoffee = findViewById(R.id.imgCoffee);

        txtName = findViewById(R.id.txtName);
        txtPrice = findViewById(R.id.txtPrice);
        txtQty = findViewById(R.id.txtQty);
        txtDesc = findViewById(R.id.txtDesc);
        txtRating = findViewById(R.id.txtRating);

        cardSmall = findViewById(R.id.cardSmall);
        cardMedium = findViewById(R.id.cardMedium);
        cardLarge = findViewById(R.id.cardLarge);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        String coffeeName = getIntent().getStringExtra("coffee_name");
        if (coffeeName != null) {
            setCoffeeData(coffeeName);
        }

        selectSize("Small");
        updatePrice();

        cardSmall.setOnClickListener(v -> selectSize("Small"));
        cardMedium.setOnClickListener(v -> selectSize("Medium"));
        cardLarge.setOnClickListener(v -> selectSize("Large"));

        btnPlus.setOnClickListener(v -> {
            qty++;
            txtQty.setText(String.valueOf(qty));
            updatePrice();
        });

        btnMinus.setOnClickListener(v -> {
            if (qty > 1) {
                qty--;
                txtQty.setText(String.valueOf(qty));
                updatePrice();
            }
        });

        btnBack.setOnClickListener(v -> finish());

        // ADD TO CART
        btnAddToCart.setOnClickListener(v -> {

            String name = txtName.getText().toString();
            String desc = txtDesc.getText().toString();
            int image = getCoffeeImage(name);


            int unitPrice = basePrice + sizePrice;
            String price = "Rp " + unitPrice;

            CoffeeModel coffee = new CoffeeModel(
                    image,
                    name,
                    desc,
                    price,
                    "coffee"
            );


            coffee.setQty(qty);

            CartManager.addToCart(coffee);

            Toast.makeText(
                    Detail.this,
                    name + " (" + qty + ") ditambahkan ke cart",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void selectSize(String size) {
        cardSmall.setCardBackgroundColor(Color.WHITE);
        cardMedium.setCardBackgroundColor(Color.WHITE);
        cardLarge.setCardBackgroundColor(Color.WHITE);
        sizePrice = 0;

        if (size.equals("Small")) {
            cardSmall.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        } else if (size.equals("Medium")) {
            sizePrice = 3000;
            cardMedium.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        } else {
            sizePrice = 5000;
            cardLarge.setCardBackgroundColor(Color.parseColor("#E6D3B3"));
        }
        updatePrice();
    }

    private void setCoffeeData(String coffee) {
        switch (coffee) {
            case "Cappuccino":
                basePrice = 25000;
                txtName.setText("Cappuccino");
                txtRating.setText("4.7 ★");
                txtDesc.setText("Nikmati keseimbangan sempurna antara espresso yang kaya rasa, susu hangat, dan foam lembut.");
                imgCoffee.setImageResource(R.drawable.cappuccino);
                break;

            case "Mocha":
                basePrice = 27000;
                txtName.setText("Mocha");
                txtRating.setText("4.8 ★");
                txtDesc.setText("Perpaduan espresso, cokelat, dan susu yang creamy dan hangat.");
                imgCoffee.setImageResource(R.drawable.mocha);
                break;

            case "Americano":
                basePrice = 24000;
                txtName.setText("Americano");
                txtRating.setText("4.6 ★");
                txtDesc.setText("Kopi hitam dengan rasa bersih dan autentik.");
                imgCoffee.setImageResource(R.drawable.americano);
                break;

            case "Espresso":
                basePrice = 25000;
                txtName.setText("Espresso");
                txtRating.setText("4.7 ★");
                txtDesc.setText("Kopi pekat dengan karakter kuat dan aroma tajam.");
                imgCoffee.setImageResource(R.drawable.espresso);
                break;

            case "Butterscotch Iced Coffee":
                basePrice = 30000;
                txtName.setText("Butterscotch Iced Coffee");
                txtRating.setText("4.9 ★");
                txtDesc.setText("Kopi dingin manis dengan saus butterscotch.");
                imgCoffee.setImageResource(R.drawable.butterscotchicedcoffee);
                break;

            case "Brown Sugar Iced Coffee":
                basePrice = 28000;
                txtName.setText("Brown Sugar Iced Coffee");
                txtRating.setText("4.8 ★");
                txtDesc.setText("Kopi dingin dengan manis gula merah.");
                imgCoffee.setImageResource(R.drawable.brownsugaricedcoffee);
                break;
        }
    }

    private void updatePrice() {
        int total = (basePrice + sizePrice) * qty;
        txtPrice.setText("Rp " + total);
    }

    private int getCoffeeImage(String name) {
        switch (name) {
            case "Cappuccino": return R.drawable.cappuccino;
            case "Mocha": return R.drawable.mocha;
            case "Americano": return R.drawable.americano;
            case "Espresso": return R.drawable.espresso;
            case "Butterscotch Iced Coffee": return R.drawable.butterscotchicedcoffee;
            case "Brown Sugar Iced Coffee": return R.drawable.brownsugaricedcoffee;
            default: return R.drawable.cappuccino;
        }
    }
}
