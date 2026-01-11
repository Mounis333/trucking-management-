package com.example.truckingmanagementsystem.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.database.TruckProDatabase;
import com.example.truckingmanagementsystem.data.local.entity.User;
import com.example.truckingmanagementsystem.databinding.ActivityLoginBinding;
import com.example.truckingmanagementsystem.ui.dashboard.DashboardActivity;
import com.example.truckingmanagementsystem.utils.Constants;
import com.example.truckingmanagementsystem.utils.SessionManager;
import com.example.truckingmanagementsystem.utils.Utils;

import java.util.concurrent.Executor;

/**
 * Login Activity with email/password and biometric authentication
 */
public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private SessionManager sessionManager;
    private TruckProDatabase database;
    private BiometricPrompt biometricPrompt;
    private BiometricPrompt.PromptInfo promptInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sessionManager = new SessionManager(this);
        database = TruckProDatabase.getInstance(this);

        setupUI();
        setupBiometric();
        insertDemoUsers();
    }

    private void setupUI() {
        // Login button click
        binding.btnLogin.setOnClickListener(v -> attemptLogin());

        // Register link
        binding.tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        // Forgot password
        binding.tvForgotPassword.setOnClickListener(v -> {
            startActivity(new Intent(this, ForgotPasswordActivity.class));
        });

        // Biometric login
        binding.btnBiometric.setOnClickListener(v -> {
            if (sessionManager.isBiometricEnabled() && sessionManager.getRememberMe()) {
                showBiometricPrompt();
            } else {
                Toast.makeText(this, "Please login with password first and enable biometric", Toast.LENGTH_SHORT)
                        .show();
            }
        });

        // Remember me checkbox
        if (sessionManager.getRememberMe()) {
            binding.cbRememberMe.setChecked(true);
            binding.etEmail.setText(sessionManager.getUserEmail());
        }
    }

    private void setupBiometric() {
        BiometricManager biometricManager = BiometricManager.from(this);
        int canAuthenticate = biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK);

        if (canAuthenticate == BiometricManager.BIOMETRIC_SUCCESS) {
            binding.btnBiometric.setVisibility(View.VISIBLE);

            Executor executor = ContextCompat.getMainExecutor(this);
            biometricPrompt = new BiometricPrompt(this, executor, new BiometricPrompt.AuthenticationCallback() {
                @Override
                public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                    super.onAuthenticationSucceeded(result);
                    // Login with saved credentials
                    navigateToDashboard();
                }

                @Override
                public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                    super.onAuthenticationError(errorCode, errString);
                    Toast.makeText(LoginActivity.this, "Authentication error: " + errString, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onAuthenticationFailed() {
                    super.onAuthenticationFailed();
                    Toast.makeText(LoginActivity.this, "Authentication failed", Toast.LENGTH_SHORT).show();
                }
            });

            promptInfo = new BiometricPrompt.PromptInfo.Builder()
                    .setTitle(getString(R.string.biometric_prompt_title))
                    .setSubtitle(getString(R.string.biometric_prompt_subtitle))
                    .setNegativeButtonText(getString(R.string.biometric_prompt_negative))
                    .build();
        } else {
            binding.btnBiometric.setVisibility(View.GONE);
        }
    }

    private void showBiometricPrompt() {
        if (biometricPrompt != null && promptInfo != null) {
            biometricPrompt.authenticate(promptInfo);
        }
    }

    private void attemptLogin() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        // Validate inputs
        if (!Utils.isValidEmail(email)) {
            binding.tilEmail.setError(getString(R.string.invalid_email));
            return;
        }
        binding.tilEmail.setError(null);

        if (password.isEmpty()) {
            binding.tilPassword.setError(getString(R.string.invalid_password));
            return;
        }
        binding.tilPassword.setError(null);

        // Show loading
        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnLogin.setEnabled(false);

        // Perform login on background thread
        new Thread(() -> {
            User user = database.userDao().login(email, password);

            runOnUiThread(() -> {
                binding.progressBar.setVisibility(View.GONE);
                binding.btnLogin.setEnabled(true);

                if (user != null && user.isActive()) {
                    // Login successful
                    sessionManager.createLoginSession(
                            user.getId(),
                            user.getFullName(),
                            user.getEmail(),
                            user.getRole());

                    if (binding.cbRememberMe.isChecked()) {
                        sessionManager.setRememberMe(true);
                    }

                    Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show();
                    navigateToDashboard();
                } else {
                    // Login failed
                    Toast.makeText(this, getString(R.string.login_failed), Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }

    private void navigateToDashboard() {
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    /**
     * Insert demo users for testing
     */
    private void insertDemoUsers() {
        new Thread(() -> {
            if (database.userDao().getUserCount() == 0) {
                long now = System.currentTimeMillis();

                // Admin user
                User admin = new User();
                admin.setId("U001");
                admin.setEmail("admin@truckpro.com");
                admin.setPassword("Admin@123");
                admin.setFirstName("John");
                admin.setLastName("Admin");
                admin.setPhone("5551234567");
                admin.setRole(Constants.ROLE_ADMIN);
                admin.setActive(true);
                admin.setCreatedAt(now);
                admin.setUpdatedAt(now);
                database.userDao().insert(admin);

                // Dispatcher user
                User dispatcher = new User();
                dispatcher.setId("U002");
                dispatcher.setEmail("dispatcher@truckpro.com");
                dispatcher.setPassword("Dispatch@123");
                dispatcher.setFirstName("Sarah");
                dispatcher.setLastName("Dispatcher");
                dispatcher.setPhone("5559876543");
                dispatcher.setRole(Constants.ROLE_DISPATCHER);
                dispatcher.setActive(true);
                dispatcher.setCreatedAt(now);
                dispatcher.setUpdatedAt(now);
                database.userDao().insert(dispatcher);

                // Driver user
                User driver = new User();
                driver.setId("U003");
                driver.setEmail("driver@truckpro.com");
                driver.setPassword("Driver@123");
                driver.setFirstName("Mike");
                driver.setLastName("Driver");
                driver.setPhone("5555551234");
                driver.setRole(Constants.ROLE_DRIVER);
                driver.setActive(true);
                driver.setCreatedAt(now);
                driver.setUpdatedAt(now);
                database.userDao().insert(driver);

                // Accountant user
                User accountant = new User();
                accountant.setId("U004");
                accountant.setEmail("accountant@truckpro.com");
                accountant.setPassword("Account@123");
                accountant.setFirstName("Lisa");
                accountant.setLastName("Accountant");
                accountant.setPhone("5552223333");
                accountant.setRole(Constants.ROLE_ACCOUNTANT);
                accountant.setActive(true);
                accountant.setCreatedAt(now);
                accountant.setUpdatedAt(now);
                database.userDao().insert(accountant);
            }
        }).start();
    }
}
