package com.example.kalavidarabalaga;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button callButton, callButton2, callButton3, profileButton;
    Button bookButton, searchButton;

    TextView artist1;

    EditText searchBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // BUTTONS
        callButton = findViewById(R.id.callButton);
        callButton2 = findViewById(R.id.callButton2);
        callButton3 = findViewById(R.id.callButton3);

        bookButton = findViewById(R.id.bookButton);
        profileButton = findViewById(R.id.profileButton);

        // SEARCH
        searchBar = findViewById(R.id.searchBar);
        searchButton = findViewById(R.id.searchButton);

        // TEXTVIEW
        artist1 = findViewById(R.id.artist1);

        // SEARCH BUTTON
        searchButton.setOnClickListener(v -> {

            String search = searchBar.getText().toString().trim();

            if (search.equalsIgnoreCase("yakshagana")) {

                artist1.setText("Yakshagana Group");

                Toast.makeText(this,
                        "Yakshagana Artist Found!",
                        Toast.LENGTH_SHORT).show();

            } else if (search.equalsIgnoreCase("dollu")) {

                artist1.setText("Dollu Kunitha Team");

                Toast.makeText(this,
                        "Dollu Kunitha Team Found!",
                        Toast.LENGTH_SHORT).show();

            } else if (search.equalsIgnoreCase("veeragase")) {

                artist1.setText("Veeragase Team");

                Toast.makeText(this,
                        "Veeragase Team Found!",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Artist Not Found",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // CALL BUTTON 1
        callButton.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Calling Dollu Kunitha Team...",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:9876543210"));
            startActivity(intent);
        });

        // CALL BUTTON 2
        callButton2.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Calling Yakshagana Group...",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:9876500000"));
            startActivity(intent);
        });

        // CALL BUTTON 3
        callButton3.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Calling Veeragase Team...",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:9876511111"));
            startActivity(intent);
        });

        // ARTIST CLICK
        artist1.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Artist Selected",
                    Toast.LENGTH_SHORT).show();
        });

        // BOOK BUTTON
        bookButton.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Artist Booking Requested!",
                    Toast.LENGTH_SHORT).show();
        });

        // PROFILE BUTTON
        profileButton.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);

        });
    }
}