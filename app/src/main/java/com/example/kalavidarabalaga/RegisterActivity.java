package com.example.kalavidarabalaga;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, password;
    Button registerBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        registerBtn = findViewById(R.id.registerBtn);

        registerBtn.setOnClickListener(v -> {

            String userEmail = email.getText().toString();

            if(!userEmail.endsWith(".com")) {

                email.setError("Enter valid email ending with .com");

            } else {

                Toast.makeText(this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT).show();

            }

        });
    }
}