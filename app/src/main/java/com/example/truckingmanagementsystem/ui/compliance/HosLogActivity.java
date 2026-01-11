package com.example.truckingmanagementsystem.ui.compliance;

import android.os.Bundle;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.entity.HosLog;
import com.example.truckingmanagementsystem.databinding.ActivityHosLogBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.utils.Constants;
import com.example.truckingmanagementsystem.utils.HosEngine;

import java.util.ArrayList;
import java.util.List;

public class HosLogActivity extends BaseActivity {

    private ActivityHosLogBinding binding;
    private HosLogAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHosLogBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Hours of Service", true);

        setupRecyclerView();
        setupButtons();

        // Demo Data
        loadDemoData();
    }

    private void setupRecyclerView() {
        adapter = new HosLogAdapter();
        binding.rvLogs.setLayoutManager(new LinearLayoutManager(this));
        binding.rvLogs.setAdapter(adapter);
    }

    private void setupButtons() {
        binding.btnOffDuty.setOnClickListener(v -> updateStatus(Constants.HOS_STATUS_OFF_DUTY));
        binding.btnSleeper.setOnClickListener(v -> updateStatus(Constants.HOS_STATUS_SLEEPER));
        binding.btnDriving.setOnClickListener(v -> updateStatus(Constants.HOS_STATUS_DRIVING));
        binding.btnOnDuty.setOnClickListener(v -> updateStatus(Constants.HOS_STATUS_ON_DUTY));
    }

    private void updateStatus(String status) {
        Toast.makeText(this, "Status Changed to: " + status, Toast.LENGTH_SHORT).show();
        // Here we would insert a new log into Room DB
    }

    private void loadDemoData() {
        List<HosLog> demoLogs = new ArrayList<>();

        HosLog l1 = new HosLog();
        l1.setStatus(Constants.HOS_STATUS_OFF_DUTY);
        l1.setStartTime(System.currentTimeMillis() - 36000000);
        l1.setDurationMinutes(600);
        HosLog l2 = new HosLog();
        l2.setStatus(Constants.HOS_STATUS_ON_DUTY);
        l2.setStartTime(System.currentTimeMillis() - 7200000);
        l2.setDurationMinutes(30);
        HosLog l3 = new HosLog();
        l3.setStatus(Constants.HOS_STATUS_DRIVING);
        l3.setStartTime(System.currentTimeMillis() - 5400000);
        l3.setDurationMinutes(240);

        demoLogs.add(l3);
        demoLogs.add(l2);
        demoLogs.add(l1);

        adapter.submitList(demoLogs);

        // Update Gauges (using HosEngine)
        long driveRemaining = HosEngine.calculateSafeDriveTime(demoLogs);
        binding.tvDriveRemaining.setText(formatMinutes(driveRemaining));
    }

    private String formatMinutes(long minutes) {
        long h = minutes / 60;
        long m = minutes % 60;
        return String.format("%02d:%02d", h, m);
    }
}
