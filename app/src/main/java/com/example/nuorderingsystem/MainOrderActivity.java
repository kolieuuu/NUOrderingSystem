package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainOrderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.order_page);

        TextView customerName = findViewById(R.id.customerName);
        TextView orderItem = findViewById(R.id.orderItem);
        TextView priceItem = findViewById(R.id.priceItem);
        Button orderShare = findViewById(R.id.orderShare);

        String username = getIntent().getStringExtra("username");
        String item = getIntent().getStringExtra("items");
        int total = getIntent().getIntExtra("total", 0);

        if (username != null && !username.isEmpty()) {
            customerName.setText("Customer: " + username);
        } else {
            customerName.setText("Customer: Guest");
        }

        if (item != null && !item.isEmpty()) {
            orderItem.setText("Item: " + item);
        } else {
            orderItem.setText("Item: None");
        }

        priceItem.setText("Price: ₱" + total);

        orderShare.setOnClickListener(v -> {
            String currentCustomer = username != null && !username.isEmpty() ? username : "Guest";
            String currentItem = item != null && !item.isEmpty() ? item : "None";
            String shareMessage = "Order Summary:\n" +
                    "Customer: " + currentCustomer + "\n" +
                    "Item: " + currentItem + "\n" +
                    "Total Price: ₱" + total;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share Order via"));
        });
    }
}
