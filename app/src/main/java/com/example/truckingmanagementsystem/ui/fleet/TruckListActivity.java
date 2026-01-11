package com.example.truckingmanagementsystem.ui.fleet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.database.TruckProDatabase;
import com.example.truckingmanagementsystem.data.local.entity.Truck;
import com.example.truckingmanagementsystem.databinding.ActivityListBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

import java.util.List;

/**
 * Truck List Activity - displays all trucks in fleet
 */
public class TruckListActivity extends BaseActivity {

    private ActivityListBinding binding;
    private TruckProDatabase database;
    private TruckAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        database = TruckProDatabase.getInstance(this);

        setupToolbar(binding.toolbar, getString(R.string.trucks), true);
        setupRecyclerView();
        setupFab();
        loadTrucks();
    }

    private void setupRecyclerView() {
        adapter = new TruckAdapter(truck -> {
            Intent intent = new Intent(this, TruckDetailActivity.class);
            intent.putExtra("truckId", truck.getId());
            startActivity(intent);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }

    private void setupFab() {
        binding.fab.setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditTruckActivity.class));
        });
    }

    private void loadTrucks() {
        binding.progressBar.setVisibility(View.VISIBLE);

        LiveData<List<Truck>> trucksLiveData = database.truckDao().getAllActiveTrucks();
        trucksLiveData.observe(this, trucks -> {
            binding.progressBar.setVisibility(View.GONE);

            if (trucks != null && !trucks.isEmpty()) {
                adapter.setTrucks(trucks);
                binding.recyclerView.setVisibility(View.VISIBLE);
                binding.layoutEmpty.setVisibility(View.GONE);
            } else {
                binding.recyclerView.setVisibility(View.GONE);
                binding.layoutEmpty.setVisibility(View.VISIBLE);
                binding.tvEmptyMessage.setText("No trucks found. Add your first truck!");
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTrucks();
    }
}
