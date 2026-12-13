package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtUserEmailDisplay = findViewById(R.id.txtUserEmailDisplay);
        String email = getIntent().getStringExtra("USER_EMAIL");
        if (email != null && !email.isEmpty()) {
            txtUserEmailDisplay.setText(email);
        }

        CardView cardBookRide = findViewById(R.id.cardBookRide);
        CardView cardMyRides = findViewById(R.id.cardMyRides);
        CardView cardHistory = findViewById(R.id.cardHistory);
        CardView cardWallet = findViewById(R.id.cardWallet);
        CardView cardPromos = findViewById(R.id.cardPromos);
        CardView cardProfile = findViewById(R.id.cardProfile);

        cardBookRide.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, BookRideActivity.class);
            startActivity(intent);
        });

        cardMyRides.setOnClickListener(v -> {
            Toast.makeText(this, "Opening My Active Rides", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(DashboardActivity.this, RideHistoryActivity.class);
            startActivity(intent);
        });

        cardHistory.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, RideHistoryActivity.class);
            startActivity(intent);
        });

        cardWallet.setOnClickListener(v -> Toast.makeText(this, "Wallet Balance: $45.00", Toast.LENGTH_SHORT).show());

        cardPromos.setOnClickListener(v -> Toast.makeText(this, "Available Promo: 20% OFF RideEase", Toast.LENGTH_SHORT).show());

        cardProfile.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}
