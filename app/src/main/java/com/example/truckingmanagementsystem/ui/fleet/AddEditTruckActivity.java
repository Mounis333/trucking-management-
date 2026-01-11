package com.example.truckingmanagementsystem.ui.fleet;

import android.os.Bundle;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityAddEditBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

/**
 * Add/Edit Truck Activity
 */
public class AddEditTruckActivity extends BaseActivity {

    private ActivityAddEditBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String truckId = getIntent().getStringExtra("truckId");
        boolean isEdit = truckId != null;

        setupToolbar(binding.toolbar, isEdit ? getString(R.string.edit_truck) : getString(R.string.add_truck), true);
    }
}
