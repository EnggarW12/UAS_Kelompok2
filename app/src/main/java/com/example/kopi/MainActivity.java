package com.example.kopi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGetStarted = findViewById(R.id.btnGetStarted);

        // AMBIL USERNAME DARI LOGIN
        String username = getIntent().getStringExtra("username");

        btnGetStarted.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Dashboard.class);

            // TERUSKAN KE DASHBOARD
            intent.putExtra("username", username);

            startActivity(intent);
            finish();
        });
    }
}
