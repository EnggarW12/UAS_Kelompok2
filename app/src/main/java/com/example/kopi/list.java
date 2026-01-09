package com.example.kopi;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class list extends AppCompatActivity {


    ImageButton btnEspresso;
    ImageButton btnAddCappuccino;
    ImageButton btnAddMocha;
    ImageButton btnAmericano;
    ImageButton btnButterscotch;
    ImageButton btnBrownSugar;
    CardView cardCappuccino, cardMocha, cardAmericano,
            cardEspresso, cardButterscotch, cardBrownSugar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list);

        // ImageButton
        btnAddCappuccino = findViewById(R.id.btnAddCappuccino);
        btnAddMocha = findViewById(R.id.btnAddMocha);
        btnAmericano = findViewById(R.id.btnAddAmericano);
        btnEspresso = findViewById(R.id.btnAddEspresso);
        btnButterscotch = findViewById(R.id.btnAddButterscotch);
        btnBrownSugar = findViewById(R.id.btnAddBrownSugar);

        // CardView
        cardCappuccino = findViewById(R.id.cardCappuccino);
        cardMocha = findViewById(R.id.cardMocha);
        cardAmericano = findViewById(R.id.cardAmericano);
        cardEspresso = findViewById(R.id.cardEspresso);
        cardButterscotch = findViewById(R.id.cardButterscotch);
        cardBrownSugar = findViewById(R.id.cardBrownSugar);

        // CARDVIEW → HALAMAN DETAIL
        cardCappuccino.setOnClickListener(v -> openDetail("Cappuccino"));
        cardMocha.setOnClickListener(v -> openDetail("Mocha"));
        cardAmericano.setOnClickListener(v -> openDetail("Americano"));
        cardEspresso.setOnClickListener(v -> openDetail("Espresso"));
        cardButterscotch.setOnClickListener(v -> openDetail("Butterscotch Iced Coffee"));
        cardBrownSugar.setOnClickListener(v -> openDetail("Brown Sugar Iced Coffee"));

        // TOMBOL +
        btnAddCappuccino.setOnClickListener(v -> showToast("Cappuccino ditambahkan"));
        btnAddMocha.setOnClickListener(v -> showToast("Mocha ditambahkan"));
        btnAmericano.setOnClickListener(v -> showToast("Americano ditambahkan"));
        btnEspresso.setOnClickListener(v -> showToast("Espresso ditambahkan"));
        btnButterscotch.setOnClickListener(v -> showToast("Butterscotch ditambahkan"));
        btnBrownSugar.setOnClickListener(v -> showToast("Brown Sugar ditambahkan"));
    }


    private void openDetail(String coffeeName) {
        Intent intent = new Intent(list.this, Detail.class);
        intent.putExtra("coffee_name", coffeeName);
        startActivity(intent);
    }

    private void showToast(String text) {
        View toastView = getLayoutInflater().inflate(R.layout.toast_success, null);
        TextView tvToast = toastView.findViewById(R.id.tvToastText);
        tvToast.setText(text);

        Toast toast = new Toast(list.this);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);
        toast.show();
    }
}
