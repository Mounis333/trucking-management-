package com.example.truckingmanagementsystem.ui.customers;

import android.os.Bundle;
import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityListBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

public class CustomerListActivity extends BaseActivity {
    private ActivityListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setupToolbar(binding.toolbar, getString(R.string.customers), true);
    }
}
