package com.example.truckingmanagementsystem.ui.compliance;

import android.os.Bundle;
import android.widget.Toast;

import com.example.truckingmanagementsystem.databinding.ActivityDvirBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

public class DvirActivity extends BaseActivity {

    private ActivityDvirBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDvirBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Use custom toolbar setup if BaseActivity requires it, or default
        // BaseActivity assumes a toolbar in layout with id 'toolbar' usually,
        // but here we used a ScrollView root without explicit toolbar include in the
        // XML root.
        // Let's assume we might need to add one or use getSupportActionBar() if theme
        // provides it.
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("DVIR Inspection");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        binding.btnSubmit.setOnClickListener(v -> submitReport());
    }

    private void submitReport() {
        boolean hasDefects = binding.cbBrakes.isChecked() ||
                binding.cbLights.isChecked() ||
                binding.cbTires.isChecked() ||
                binding.cbEngine.isChecked();

        String condition = hasDefects ? "DEFECTS FOUND" : "SATISFACTORY";
        String type = binding.rbPreTrip.isChecked() ? "PRE_TRIP" : "POST_TRIP";

        // In real app, save to Room DB
        Toast.makeText(this, "DVIR Submitted: " + condition, Toast.LENGTH_LONG).show();
        finish();
    }
}
