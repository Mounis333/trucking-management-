package com.example.truckingmanagementsystem.ui.dispatch;

import android.os.Bundle;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityDispatchBoardBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.ui.fleet.DriverAdapter;

public class DispatchBoardActivity extends BaseActivity {

    private ActivityDispatchBoardBinding binding;
    private DriverAdapter driverAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDispatchBoardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // This is a specialized activity, so we manage the toolbar differently if
        // needed,
        // or just use transparent status bar.

        setupViews();
    }

    private void setupViews() {
        // Setup Bottom Sheet Recycler View
        binding.rvRecommendedDrivers.setLayoutManager(new LinearLayoutManager(this));
        driverAdapter = new DriverAdapter(driver -> {
            Toast.makeText(this, "Assigning Load to " + driver.getFirstName(), Toast.LENGTH_SHORT).show();
        });
        binding.rvRecommendedDrivers.setAdapter(driverAdapter);

        binding.fabOptimize.setOnClickListener(v -> {
            Toast.makeText(this, "Running AI Route Optimization...", Toast.LENGTH_LONG).show();
            // Call SmartDispatchUtils.optimizeRoutes()
        });
    }
}
