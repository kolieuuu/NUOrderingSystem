package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainPageActivity extends AppCompatActivity {
    private RadioButton macaroon;
    private RadioButton iceCream;
    private RadioButton swissRoll;
    private String username = "Guest";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_page);

        TextView welcomeText = findViewById(R.id.bannerText1);
        macaroon = findViewById(R.id.checkMacaroon);
        iceCream = findViewById(R.id.checkIceCream);
        swissRoll = findViewById(R.id.checkSwissRoll);
        Button orderView = findViewById(R.id.orderView);

        // Single choice selection: uncheck other options when one is clicked
        macaroon.setOnClickListener(v -> {
            iceCream.setChecked(false);
            swissRoll.setChecked(false);
        });

        iceCream.setOnClickListener(v -> {
            macaroon.setChecked(false);
            swissRoll.setChecked(false);
        });

        swissRoll.setOnClickListener(v -> {
            macaroon.setChecked(false);
            iceCream.setChecked(false);
        });

        String passedName = getIntent().getStringExtra("username");
        if (passedName != null && !passedName.isEmpty()) {
            username = passedName;
            welcomeText.setText("Hello, " + username + "!!");
        }

        orderView.setOnClickListener(view -> {
            final String selectedItem;
            final int total;
//price
            if (macaroon.isChecked()) {
                selectedItem = "Macaroon";
                total = 35;
            } else if (iceCream.isChecked()) {
                selectedItem = "Ice Cream";
                total = 40;
            } else if (swissRoll.isChecked()) {
                selectedItem = "Swiss Roll";
                total = 50;
            } else {
                selectedItem = null;
                total = 0;
            }

            if (selectedItem == null) {
                Toast.makeText(this,
                        "Please select an item",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    MainPageActivity.this,
                    MainOrderActivity.class
            );
            intent.putExtra("username", username);
            intent.putExtra("items", selectedItem);
            intent.putExtra("total", total);
            startActivity(intent);
        });
    }
}
