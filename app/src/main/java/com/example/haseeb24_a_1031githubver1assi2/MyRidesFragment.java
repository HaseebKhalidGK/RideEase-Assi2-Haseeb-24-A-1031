package com.example.haseeb24_a_1031githubver1assi2;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyRidesFragment extends Fragment {

    private ArrayList<RideItem> rideList;
    private RideAdapter rideAdapter;
    private RideDatabaseHelper dbHelper;
    private ExecutorService executorService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_rides, container, false);

        ListView listViewMyRides = view.findViewById(R.id.listViewMyRides);
        Button btnSyncApi = view.findViewById(R.id.btnSyncApi);

        dbHelper = new RideDatabaseHelper(requireContext());
        dbHelper.insertSampleDataIfEmpty();

        // Load rides from SQLite database (Offline Storage)
        loadRidesFromDatabase();

        rideAdapter = new RideAdapter(requireContext(), R.layout.item_ride, rideList);
        listViewMyRides.setAdapter(rideAdapter);

        // Register for Context Menu
        registerForContextMenu(listViewMyRides);

        executorService = Executors.newSingleThreadExecutor();

        // Sync API Button click (External API Demo off UI thread)
        btnSyncApi.setOnClickListener(v -> syncRidesFromApi());

        return view;
    }

    private void loadRidesFromDatabase() {
        List<RideItem> dbRides = dbHelper.getRidesByType("ACTIVE");
        rideList = new ArrayList<>(dbRides);
    }

    private void syncRidesFromApi() {
        Toast.makeText(getContext(), "Syncing rides from API...", Toast.LENGTH_SHORT).show();

        executorService.execute(() -> {
            try {
                // 1. GET Request demo
                URL url = new URL("https://jsonplaceholder.typicode.com/posts?_limit=3");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder result = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line);
                    }
                    reader.close();

                    // Simple mock parsing from JSON response titles
                    String jsonResponse = result.toString();
                    // Add a synced ride item to SQLite & list
                    RideItem syncedRide = new RideItem("sync_" + System.currentTimeMillis(), "Synced API Ride", "$18.50 • Online Synced");
                    dbHelper.addRide(syncedRide, "ACTIVE");

                    // 2. POST Request demo
                    performPostDemo();

                    requireActivity().runOnUiThread(() -> {
                        loadRidesFromDatabase();
                        rideAdapter.clear();
                        rideAdapter.addAll(rideList);
                        rideAdapter.notifyDataSetChanged();
                        Toast.makeText(getContext(), "API Sync & POST Successful!", Toast.LENGTH_LONG).show();
                    });
                } else {
                    requireActivity().runOnUiThread(() ->
                            Toast.makeText(getContext(), "API Sync Failed: HTTP " + responseCode, Toast.LENGTH_SHORT).show()
                    );
                }
                conn.disconnect();
            } catch (Exception e) {
                e.printStackTrace();
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "Network Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
            }
        });
    }

    private void performPostDemo() {
        try {
            URL postUrl = new URL("https://jsonplaceholder.typicode.com/posts");
            HttpURLConnection postConn = (HttpURLConnection) postUrl.openConnection();
            postConn.setRequestMethod("POST");
            postConn.setRequestProperty("Content-Type", "application/json; utf-8");
            postConn.setRequestProperty("Accept", "application/json");
            postConn.setDoOutput(true);

            String jsonInputString = "{\"title\": \"RideBooking\", \"body\": \"Haseeb 24-A-1031 RideEase\", \"userId\": 1}";
            try (OutputStream os = postConn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int postResponse = postConn.getResponseCode();
            postConn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.listViewMyRides) {
            requireActivity().getMenuInflater().inflate(R.menu.context_menu_ride, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return super.onContextItemSelected(item);

        int position = info.position;
        int itemId = item.getItemId();

        if (itemId == R.id.ctx_edit) {
            Toast.makeText(getContext(), "Context Edit: " + rideList.get(position).getRoute(), Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.ctx_delete) {
            RideItem rideToDelete = rideList.get(position);
            rideList.remove(position);
            rideAdapter.notifyDataSetChanged();
            Toast.makeText(getContext(), "Context Delete: Ride removed", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
