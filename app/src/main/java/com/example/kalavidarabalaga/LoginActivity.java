package com.example.kalavidarabalaga;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    Button loginButton;

    TextView registerText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginButton = findViewById(R.id.loginButton);

        registerText = findViewById(R.id.registerText);

        // LOGIN BUTTON
        loginButton.setOnClickListener(v -> {

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);

        });

        // REGISTER BUTTON
        registerText.setOnClickListener(v -> {

            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);

        });
    }
}