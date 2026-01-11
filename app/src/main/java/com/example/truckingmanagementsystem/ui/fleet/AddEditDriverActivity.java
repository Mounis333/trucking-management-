package com.example.truckingmanagementsystem.ui.fleet;

import android.os.Bundle;
import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityAddEditBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

public class AddEditDriverActivity extends BaseActivity {
    private ActivityAddEditBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        String driverId = getIntent().getStringExtra("driverId");
        boolean isEdit = driverId != null;
        setupToolbar(binding.toolbar, isEdit ? getString(R.string.edit_driver) : getString(R.string.add_driver), true);
    }
}
