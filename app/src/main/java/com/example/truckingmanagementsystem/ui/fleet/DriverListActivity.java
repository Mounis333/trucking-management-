package com.example.truckingmanagementsystem.ui.fleet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.database.TruckProDatabase;
import com.example.truckingmanagementsystem.data.local.entity.Driver;
import com.example.truckingmanagementsystem.databinding.ActivityListBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

import java.util.List;

/**
 * Driver List Activity
 */
public class DriverListActivity extends BaseActivity {

    private ActivityListBinding binding;
    private TruckProDatabase database;
    private DriverAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        database = TruckProDatabase.getInstance(this);

        setupToolbar(binding.toolbar, getString(R.string.drivers), true);
        setupRecyclerView();
        setupFab();
        loadDrivers();
    }

    private void setupRecyclerView() {
        adapter = new DriverAdapter(driver -> {
            Intent intent = new Intent(this, DriverDetailActivity.class);
            intent.putExtra("driverId", driver.getId());
            startActivity(intent);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }

    private void setupFab() {
        binding.fab.setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditDriverActivity.class));
        });
    }

    private void loadDrivers() {
        binding.progressBar.setVisibility(View.VISIBLE);

        LiveData<List<Driver>> driversLiveData = database.driverDao().getAllActiveDrivers();
        driversLiveData.observe(this, drivers -> {
            binding.progressBar.setVisibility(View.GONE);

            if (drivers != null && !drivers.isEmpty()) {
                adapter.setDrivers(drivers);
                binding.recyclerView.setVisibility(View.VISIBLE);
                binding.layoutEmpty.setVisibility(View.GONE);
            } else {
                binding.recyclerView.setVisibility(View.GONE);
                binding.layoutEmpty.setVisibility(View.VISIBLE);
                binding.tvEmptyMessage.setText("No drivers found. Add your first driver!");
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDrivers();
    }
}
