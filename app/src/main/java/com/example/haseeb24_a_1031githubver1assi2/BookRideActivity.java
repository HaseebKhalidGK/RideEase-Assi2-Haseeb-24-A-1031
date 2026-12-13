package com.example.haseeb24_a_1031githubver1assi2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class BookRideActivity extends AppCompatActivity {

    private TextInputEditText etPickup, etDropoff;
    private Button btnFindDriver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_ride);

        etPickup = findViewById(R.id.etPickup);
        etDropoff = findViewById(R.id.etDropoff);
        btnFindDriver = findViewById(R.id.btnFindDriver);

        btnFindDriver.setOnClickListener(v -> {
            String pickup = etPickup.getText() != null ? etPickup.getText().toString().trim() : "";
            String dropoff = etDropoff.getText() != null ? etDropoff.getText().toString().trim() : "";

            if (pickup.isEmpty()) {
                etPickup.setError(getString(R.string.error_empty_field));
                etPickup.requestFocus();
                return;
            }

            if (dropoff.isEmpty()) {
                etDropoff.setError(getString(R.string.error_empty_field));
                etDropoff.requestFocus();
                return;
            }

            Toast.makeText(this, "Driver found! Heading to your pickup location.", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
