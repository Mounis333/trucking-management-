package com.example.truckingmanagementsystem.ui.customers;

import android.os.Bundle;
import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityAddEditBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

public class AddEditCustomerActivity extends BaseActivity {
    private ActivityAddEditBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddEditBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setupToolbar(binding.toolbar, getString(R.string.add_customer), true);
    }
}
