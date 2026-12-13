package com.example.haseeb24_a_1031githubver1assi2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class RideHistoryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ride_history, container, false);

        ListView listViewHistory = view.findViewById(R.id.listViewHistory);

        ArrayList<RideItem> historyList = new ArrayList<>();
        historyList.add(new RideItem("101", "Airport Dropoff", "$24.50 • Completed"));
        historyList.add(new RideItem("102", "Downtown Office", "$12.00 • Completed"));
        historyList.add(new RideItem("103", "Central Park", "$8.50 • Completed"));

        RideAdapter historyAdapter = new RideAdapter(requireContext(), R.layout.item_ride, historyList);
        listViewHistory.setAdapter(historyAdapter);

        return view;
    }
}
