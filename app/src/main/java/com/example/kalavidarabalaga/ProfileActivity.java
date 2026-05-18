package com.example.kalavidarabalaga;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        logoutButton = findViewById(R.id.logoutButton);

        logoutButton.setOnClickListener(v -> {

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);

        });
    }
}