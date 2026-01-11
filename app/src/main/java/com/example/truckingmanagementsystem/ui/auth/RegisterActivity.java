package com.example.truckingmanagementsystem.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.database.TruckProDatabase;
import com.example.truckingmanagementsystem.data.local.entity.User;
import com.example.truckingmanagementsystem.databinding.ActivityRegisterBinding;
import com.example.truckingmanagementsystem.utils.Constants;
import com.example.truckingmanagementsystem.utils.Utils;

import java.util.UUID;

/**
 * Registration Activity for new users
 */
public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private TruckProDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        database = TruckProDatabase.getInstance(this);
        setupUI();
    }

    private void setupUI() {
        // Setup role spinner
        String[] roles = { "Select Role", "Driver", "Dispatcher", "Accountant" };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roles);
        binding.spinnerRole.setAdapter(adapter);

        // Back button
        binding.ivBack.setOnClickListener(v -> finish());

        // Register button
        binding.btnRegister.setOnClickListener(v -> attemptRegister());

        // Login link
        binding.tvLogin.setOnClickListener(v -> {
            finish();
        });
    }

    private void attemptRegister() {
        String firstName = binding.etFirstName.getText().toString().trim();
        String lastName = binding.etLastName.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String phone = binding.etPhone.getText().toString().trim();
        String password = binding.etPassword.getText().toString();
        String confirmPassword = binding.etConfirmPassword.getText().toString();
        int rolePosition = binding.spinnerRole.getSelectedItemPosition();

        // Validate
        if (firstName.isEmpty()) {
            binding.tilFirstName.setError("First name is required");
            return;
        }
        binding.tilFirstName.setError(null);

        if (lastName.isEmpty()) {
            binding.tilLastName.setError("Last name is required");
            return;
        }
        binding.tilLastName.setError(null);

        if (!Utils.isValidEmail(email)) {
            binding.tilEmail.setError(getString(R.string.invalid_email));
            return;
        }
        binding.tilEmail.setError(null);

        if (!Utils.isValidPhone(phone)) {
            binding.tilPhone.setError("Please enter a valid phone number");
            return;
        }
        binding.tilPhone.setError(null);

        if (!Utils.isValidPassword(password)) {
            binding.tilPassword.setError("Password must be 8+ chars with uppercase, lowercase and digit");
            return;
        }
        binding.tilPassword.setError(null);

        if (!password.equals(confirmPassword)) {
            binding.tilConfirmPassword.setError(getString(R.string.passwords_dont_match));
            return;
        }
        binding.tilConfirmPassword.setError(null);

        if (rolePosition == 0) {
            Toast.makeText(this, "Please select a role", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show loading
        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnRegister.setEnabled(false);

        // Get role
        String role;
        switch (rolePosition) {
            case 1:
                role = Constants.ROLE_DRIVER;
                break;
            case 2:
                role = Constants.ROLE_DISPATCHER;
                break;
            case 3:
                role = Constants.ROLE_ACCOUNTANT;
                break;
            default:
                role = Constants.ROLE_DRIVER;
        }

        String finalRole = role;
        new Thread(() -> {
            // Check if email exists
            User existingUser = database.userDao().getUserByEmail(email);

            runOnUiThread(() -> {
                if (existingUser != null) {
                    binding.progressBar.setVisibility(View.GONE);
                    binding.btnRegister.setEnabled(true);
                    binding.tilEmail.setError("Email already registered");
                    return;
                }

                // Create new user
                long now = System.currentTimeMillis();
                User newUser = new User();
                newUser.setId("U" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
                newUser.setEmail(email);
                newUser.setPassword(password);
                newUser.setFirstName(firstName);
                newUser.setLastName(lastName);
                newUser.setPhone(phone);
                newUser.setRole(finalRole);
                newUser.setActive(true);
                newUser.setCreatedAt(now);
                newUser.setUpdatedAt(now);

                new Thread(() -> {
                    database.userDao().insert(newUser);

                    runOnUiThread(() -> {
                        binding.progressBar.setVisibility(View.GONE);
                        binding.btnRegister.setEnabled(true);
                        Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_LONG).show();

                        Intent intent = new Intent(this, LoginActivity.class);
                        intent.putExtra("email", email);
                        startActivity(intent);
                        finish();
                    });
                }).start();
            });
        }).start();
    }
}
