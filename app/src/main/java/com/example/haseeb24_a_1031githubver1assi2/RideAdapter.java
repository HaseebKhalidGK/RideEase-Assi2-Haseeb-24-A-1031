package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class RideAdapter extends ArrayAdapter<RideItem> {

    private Context context;
    private int resourceLayout;
    private List<RideItem> rides;

    public RideAdapter(@NonNull Context context, int resource, @NonNull List<RideItem> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resourceLayout = resource;
        this.rides = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(resourceLayout, parent, false);
        }

        RideItem ride = rides.get(position);

        TextView txtRoute = view.findViewById(R.id.txtRoute);
        TextView txtDetails = view.findViewById(R.id.txtDetails);
        ImageButton btnPopupMenu = view.findViewById(R.id.btnPopupMenu);

        txtRoute.setText(ride.getRoute());
        txtDetails.setText(ride.getDetails());

        // PopupMenu implementation for each ride item
        btnPopupMenu.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(context, v);
            popupMenu.inflate(R.menu.popup_menu_ride);
            popupMenu.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.popup_edit) {
                    Toast.makeText(context, "Editing: " + ride.getRoute(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.popup_delete) {
                    rides.remove(position);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Deleted ride", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.popup_details) {
                    Toast.makeText(context, "Details: " + ride.getDetails(), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });

        return view;
    }
}
