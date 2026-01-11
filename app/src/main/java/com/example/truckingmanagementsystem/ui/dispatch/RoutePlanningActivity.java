package com.example.truckingmanagementsystem.ui.dispatch;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityRoutePlanningBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.utils.Utils;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

import java.util.ArrayList;
import java.util.List;

public class RoutePlanningActivity extends BaseActivity implements OnMapReadyCallback {

    private ActivityRoutePlanningBinding binding;
    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRoutePlanningBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Route Optimization", true);

        // Initialize Map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        binding.btnOptimize.setOnClickListener(v -> calculateRoute());
    }

    private void calculateRoute() {
        String origin = binding.etOrigin.getText().toString();
        String dest = binding.etDestination.getText().toString();

        if (origin.isEmpty() || dest.isEmpty()) {
            Toast.makeText(this, "Please enter origin and destination", Toast.LENGTH_SHORT).show();
            return;
        }

        // Mock Route Logic (In production, use Google Directions API)
        // Let's pretend we calculate distance
        double distance = 1250.5; // miles
        double speed = 60.0; // mph
        String eta = Utils.calculateETA(distance, speed);

        binding.tvDistance.setText("Distance: " + Utils.formatMiles(distance));
        binding.tvDuration.setText("Est. Time: " + eta);
        binding.layoutStats.setVisibility(View.VISIBLE);

        if (mMap != null) {
            drawMockRoute();
        }
    }

    private void drawMockRoute() {
        mMap.clear();
        // Mock Chicago to Dallas
        LatLng chicago = new LatLng(41.8781, -87.6298);
        LatLng dallas = new LatLng(32.7767, -96.7970);

        mMap.addMarker(new MarkerOptions().position(chicago).title("Origin"));
        mMap.addMarker(new MarkerOptions().position(dallas).title("Destination"));

        mMap.addPolyline(new PolylineOptions()
                .add(chicago, dallas)
                .width(10)
                .color(getResources().getColor(android.R.color.holo_blue_dark)));

        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(38, -92), 4));
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);
        // Default View US
        LatLng centerUS = new LatLng(39.8283, -98.5795);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(centerUS, 3));
    }
}
