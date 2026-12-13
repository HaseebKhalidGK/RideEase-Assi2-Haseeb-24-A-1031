package com.example.haseeb24_a_1031githubver1assi2;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class MyRidesFragment extends Fragment {

    private ArrayList<RideItem> rideList;
    private RideAdapter rideAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_rides, container, false);

        ListView listViewMyRides = view.findViewById(R.id.listViewMyRides);

        // Local Java list of sample rides
        rideList = new ArrayList<>();
        rideList.add(new RideItem("1", "Airport to Downtown", "$24.50 • Ongoing"));
        rideList.add(new RideItem("2", "Station to University", "$10.00 • Scheduled"));
        rideList.add(new RideItem("3", "Mall to Residential Area", "$15.75 • En Route"));

        rideAdapter = new RideAdapter(requireContext(), R.layout.item_ride, rideList);
        listViewMyRides.setAdapter(rideAdapter);

        // Register for Context Menu
        registerForContextMenu(listViewMyRides);

        return view;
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
            rideList.remove(position);
            rideAdapter.notifyDataSetChanged();
            Toast.makeText(getContext(), "Context Delete: Ride removed", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
