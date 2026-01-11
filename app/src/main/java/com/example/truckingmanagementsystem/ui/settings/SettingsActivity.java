package com.example.truckingmanagementsystem.ui.settings;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.example.truckingmanagementsystem.databinding.ActivitySettingsBinding;
import com.example.truckingmanagementsystem.ui.auth.LoginActivity;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.utils.SessionManager;
import com.example.truckingmanagementsystem.utils.SyncManager;

public class SettingsActivity extends BaseActivity {

    private ActivitySettingsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Settings", true);

        setupClickListeners();
    }

    private void setupClickListeners() {
        binding.layoutProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
        });

        binding.layoutCompany.setOnClickListener(v -> {
            startActivity(new Intent(this, CompanySettingsActivity.class));
        });

        binding.layoutSync.setOnClickListener(v -> {
            SyncManager.triggerImmediateSync(this);
            Toast.makeText(this, "Sync started...", Toast.LENGTH_SHORT).show();
        });

        binding.layoutExport.setOnClickListener(v -> {
            Toast.makeText(this, "Exporting data to CSV...", Toast.LENGTH_SHORT).show();
        });

        binding.btnLogout.setOnClickListener(v -> {
            new SessionManager(this).logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        binding.switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Notifications " + (isChecked ? "enabled" : "disabled"), Toast.LENGTH_SHORT).show();
        });
    }
}
