package com.example.truckingmanagementsystem.ui.auth;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityForgotPasswordBinding;
import com.example.truckingmanagementsystem.utils.Utils;

/**
 * Forgot Password Activity
 */
public class ForgotPasswordActivity extends AppCompatActivity {

    private ActivityForgotPasswordBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityForgotPasswordBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupUI();
    }

    private void setupUI() {
        binding.ivBack.setOnClickListener(v -> finish());

        binding.btnResetPassword.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();

            if (!Utils.isValidEmail(email)) {
                binding.tilEmail.setError(getString(R.string.invalid_email));
                return;
            }
            binding.tilEmail.setError(null);

            // Show loading
            binding.progressBar.setVisibility(View.VISIBLE);
            binding.btnResetPassword.setEnabled(false);

            // Simulate sending reset email
            binding.getRoot().postDelayed(() -> {
                binding.progressBar.setVisibility(View.GONE);
                binding.btnResetPassword.setEnabled(true);

                // Show success message
                binding.layoutForm.setVisibility(View.GONE);
                binding.layoutSuccess.setVisibility(View.VISIBLE);
            }, 2000);
        });

        binding.btnBackToLogin.setOnClickListener(v -> finish());
    }
}
