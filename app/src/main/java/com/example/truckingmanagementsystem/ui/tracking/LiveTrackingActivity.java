package com.example.truckingmanagementsystem.ui.tracking;

import androidx.annotation.NonNull;
import android.os.Bundle;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.entity.Truck;
import com.example.truckingmanagementsystem.data.repository.LocationRepository;
import com.example.truckingmanagementsystem.databinding.ActivityTrackingBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

public class LiveTrackingActivity extends BaseActivity implements OnMapReadyCallback {

    private ActivityTrackingBinding binding;
    private GoogleMap mMap;
    private LocationRepository locationRepository; // In real app, inject via Hilt

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTrackingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setupToolbar(binding.toolbar, getString(R.string.live_tracking), true);

        // Initialize Map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Mock Dependency Injection
        locationRepository = new LocationRepository();

        // Start simulation
        startMockUpdates();
    }

    private void startMockUpdates() {
        // Create dummy fleet
        List<Truck> mockFleet = new ArrayList<>();
        Truck t1 = new Truck();
        t1.setUnitNumber("101");
        t1.setLastLatitude(34.0522);
        t1.setLastLongitude(-118.2437);
        t1.setStatus("ON_TRIP");
        Truck t2 = new Truck();
        t2.setUnitNumber("102");
        t2.setLastLatitude(36.1699);
        t2.setLastLongitude(-115.1398);
        t2.setStatus("AVAILABLE");
        mockFleet.add(t1);
        mockFleet.add(t2);

        locationRepository.simulateFleetMovement(mockFleet);

        locationRepository.getFleetLocations().observe(this, trucks -> {
            updateMap(trucks);
            updateStats(trucks);
        });
    }

    private void updateStats(List<Truck> trucks) {
        int active = 0;
        int transit = 0;
        for (Truck t : trucks) {
            active++;
            if ("ON_TRIP".equals(t.getStatus()))
                transit++;
        }
        binding.tvActiveCount.setText(active + " Trucks");
        binding.tvTransitCount.setText(transit + " Loads");
    }

    private void updateMap(List<Truck> trucks) {
        if (mMap == null)
            return;

        mMap.clear();
        for (Truck truck : trucks) {
            LatLng pos = new LatLng(truck.getLastLatitude(), truck.getLastLongitude());

            float hue = BitmapDescriptorFactory.HUE_BLUE;
            if ("ON_TRIP".equals(truck.getStatus()))
                hue = BitmapDescriptorFactory.HUE_GREEN;
            else if ("MAINTENANCE".equals(truck.getStatus()))
                hue = BitmapDescriptorFactory.HUE_RED;

            mMap.addMarker(new MarkerOptions()
                    .position(pos)
                    .title("Unit " + truck.getUnitNumber())
                    .snippet(truck.getStatus())
                    .icon(BitmapDescriptorFactory.defaultMarker(hue)));
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // Default to US View
        LatLng centerUS = new LatLng(39.8283, -98.5795);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(centerUS, 4));

        mMap.getUiSettings().setZoomControlsEnabled(true);
    }
}
