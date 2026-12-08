package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainPageActivity extends AppCompatActivity {
    private CheckBox macaroon, iceCream, swissRoll;
    private Button orderView;
    private TextView welcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_page);

        welcomeText = findViewById(R.id.welcomeText);
        macaroon = findViewById(R.id.checkMacaroon);
        iceCream = findViewById(R.id.checkIceCream);
        swissRoll = findViewById(R.id.checkSwissRoll);
        orderView = findViewById(R.id.orderView);

        String username = getIntent().getStringExtra("username");
        if (username != null) {
            welcomeText.setText("Hello, " + username);
        }

        orderView.setOnClickListener(view -> {
            StringBuilder order = new StringBuilder();

            if (macaroon.isChecked()) {
                order.append("Macaroon\n");
            }
            if (iceCream.isChecked()) {
                order.append("Ice Cream\n");
            }
            if (swissRoll.isChecked()) {
                order.append("Swiss Roll\n");
            }

            if (order.length() == 0) {
                Toast.makeText(this,
                        "Please select an item",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Your order:\n" + order,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}