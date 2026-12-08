package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText user, password;
    private Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_page);

        user = findViewById(R.id.user);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);

        login.setOnClickListener(view -> {
            String username = user.getText().toString().trim();
            String userPassword = password.getText().toString().trim();

            if (username.isEmpty() || userPassword.isEmpty()) {
                Toast.makeText(this,
                        "Please enter your username and password",
                        Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(
                        MainActivity.this,
                        MainPageActivity.class
                );
                intent.putExtra("username", username);
                startActivity(intent);
                finish();
            }
        });
    }
}