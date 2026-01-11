package com.example.truckingmanagementsystem;

import android.app.Application;

/**
 * Application class for TruckPro TMS
 * Initializes global app state and configurations
 */
public class TruckProApp extends Application {

    private static TruckProApp instance;

    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Sync
        com.example.truckingmanagementsystem.utils.SyncManager.schedulePeriodicSync(this);
        instance = this;
    }

    public static TruckProApp getInstance() {
        return instance;
    }
}
