package com.example.truckingmanagementsystem.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.Nullable;

import com.example.truckingmanagementsystem.data.local.entity.HosLog;
import com.example.truckingmanagementsystem.utils.Constants;

import java.util.Random;

/**
 * Electronic Logging Device (ELD) Simulator
 * Simulates connection to vehicle ECM to auto-update duty status based on
 * speed.
 */
public class EldSimulatorService extends Service {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isEngineOn = false;
    private double currentSpeed = 0.0;
    private String currentStatus = Constants.HOS_STATUS_OFF_DUTY; // Default
    private final Random random = new Random();

    private final Runnable simulationRunnable = new Runnable() {
        @Override
        public void run() {
            simulateVehicleData();
            handler.postDelayed(this, 5000); // Update every 5 seconds
        }
    };

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        isEngineOn = true;
        handler.post(simulationRunnable);
        Log.d("ELD", "ELD Simulation Started");
        return START_STICKY;
    }

    private void simulateVehicleData() {
        // Simulate speed change
        if (isEngineOn) {
            // Randomly accelerate/decelerate
            currentSpeed = Math.max(0, currentSpeed + (random.nextDouble() * 10 - 3));
            if (currentSpeed > 65)
                currentSpeed = 65; // Speed limiter
        } else {
            currentSpeed = 0;
        }

        // Auto-Duty Status Logic (The core ELD requirement)
        // If speed > 5mph, MUST switch to DRIVING
        // If speed == 0 for > 5 mins, prompt for ON_DUTY

        String newStatus = currentStatus;
        if (currentSpeed > 5.0) {
            newStatus = Constants.HOS_STATUS_DRIVING;
        } else if (currentSpeed == 0 && Constants.HOS_STATUS_DRIVING.equals(currentStatus)) {
            // In real app, start a 5-min timer here before switching
            // For sim, we just stay driving until manual change or long stop
            newStatus = Constants.HOS_STATUS_ON_DUTY; // Stopped (e.g. traffic light or delivery)
        }

        if (!newStatus.equals(currentStatus)) {
            Log.i("ELD", "Auto-Duty Change: " + currentStatus + " -> " + newStatus + " (Speed: "
                    + String.format("%.1f", currentSpeed) + " mph)");
            currentStatus = newStatus;

            // TODO: Write this event to Room database via Repository
            // recordLogEvent(newStatus);

            // Broadcast update to UI
            Intent intent = new Intent("com.example.truckingmanagementsystem.ELD_UPDATE");
            intent.putExtra("status", currentStatus);
            intent.putExtra("speed", currentSpeed);
            sendBroadcast(intent);
        }
    }

    @Override
    public void onDestroy() {
        isEngineOn = false;
        handler.removeCallbacks(simulationRunnable);
        super.onDestroy();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
