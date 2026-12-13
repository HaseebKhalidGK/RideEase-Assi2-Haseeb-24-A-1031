package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        CardView cardBookRide = view.findViewById(R.id.cardBookRide);
        CardView cardMyRides = view.findViewById(R.id.cardMyRides);
        CardView cardHistory = view.findViewById(R.id.cardHistory);
        CardView cardWallet = view.findViewById(R.id.cardWallet);
        CardView cardPromos = view.findViewById(R.id.cardPromos);
        CardView cardProfile = view.findViewById(R.id.cardProfile);

        cardBookRide.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), BookRideActivity.class);
            startActivity(intent);
        });

        cardMyRides.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Navigating to My Rides", Toast.LENGTH_SHORT).show();
            // Switch to My Rides tab if in DashboardActivity
            if (getActivity() instanceof DashboardActivity) {
                ((DashboardActivity) getActivity()).switchToTab(1);
            }
        });

        cardHistory.setOnClickListener(v -> {
            if (getActivity() instanceof DashboardActivity) {
                ((DashboardActivity) getActivity()).switchToTab(2);
            }
        });

        cardWallet.setOnClickListener(v -> Toast.makeText(getContext(), "Wallet Balance: $45.00", Toast.LENGTH_SHORT).show());
        cardPromos.setOnClickListener(v -> Toast.makeText(getContext(), "Available Promo: 20% OFF RideEase", Toast.LENGTH_SHORT).show());

        cardProfile.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ProfileActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
