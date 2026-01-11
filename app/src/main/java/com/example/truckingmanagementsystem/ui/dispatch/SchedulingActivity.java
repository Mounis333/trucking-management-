package com.example.truckingmanagementsystem.ui.dispatch;

import android.os.Bundle;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.databinding.ActivitySchedulingBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.ui.dispatch.LoadAdapter;
import com.example.truckingmanagementsystem.utils.Utils;

import java.util.ArrayList;
import java.util.Date;

public class SchedulingActivity extends BaseActivity {

    private ActivitySchedulingBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySchedulingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Schedule", true);

        binding.calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            String date = (month + 1) + "/" + dayOfMonth + "/" + year;
            binding.tvSelectedDate.setText("Schedule for: " + date);
            loadMockSchedule(date);
        });

        // Initialize with today
        binding.tvSelectedDate.setText("Today's Schedule");
        setupRecyclerView();
    }

    private void setupRecyclerView() {
        binding.rvScheduled.setLayoutManager(new LinearLayoutManager(this));
        // In real app, use ViewModel and LiveData
        LoadAdapter adapter = new LoadAdapter();
        binding.rvScheduled.setAdapter(adapter);
    }

    private void loadMockSchedule(String date) {
        // Mock data fetch
        Toast.makeText(this, "Loading schedule for " + date, Toast.LENGTH_SHORT).show();
    }
}
