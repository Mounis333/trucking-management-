package com.example.truckingmanagementsystem.ui.splash;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.ui.auth.LoginActivity;
import com.example.truckingmanagementsystem.ui.dashboard.DashboardActivity;
import com.example.truckingmanagementsystem.utils.SessionManager;

/**
 * Splash Activity - Entry point of the application
 * Shows branding and checks authentication state
 */
@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 1500; // 1.5 seconds
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Install splash screen
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        sessionManager = new SessionManager(this);

        // Keep splash screen visible for branding
        splashScreen.setKeepOnScreenCondition(() -> false);

        // Check auth state and navigate after delay
        new Handler(Looper.getMainLooper()).postDelayed(this::navigateToNextScreen, SPLASH_DELAY);
    }

    private void navigateToNextScreen() {
        Intent intent;

        if (sessionManager.isLoggedIn()) {
            // User is logged in, go to dashboard
            intent = new Intent(this, DashboardActivity.class);
        } else {
            // User not logged in, go to login
            intent = new Intent(this, LoginActivity.class);
        }

        startActivity(intent);
        finish();

        // Smooth transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
