package com.example.truckingmanagementsystem.ui.customers;

import android.os.Bundle;
import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityDetailBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

public class CustomerDetailActivity extends BaseActivity {
    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setupToolbar(binding.toolbar, getString(R.string.customer_details), true);
    }
}
