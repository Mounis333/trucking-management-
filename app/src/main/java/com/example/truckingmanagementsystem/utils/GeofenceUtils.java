package com.example.truckingmanagementsystem.utils;

import android.location.Location;

/**
 * Utility class for Geofencing operations.
 * Detects if a truck has entered or exited a customer facility.
 */
public class GeofenceUtils {

    // Industrial standard: 0.5 mile radius for facility logic
    private static final float GEOFENCE_RADIUS_METERS = 800;

    public static boolean isInsideGeofence(double truckLat, double truckLng, double targetLat, double targetLng) {
        float[] results = new float[1];
        Location.distanceBetween(truckLat, truckLng, targetLat, targetLng, results);
        return results[0] <= GEOFENCE_RADIUS_METERS;
    }

    /**
     * Determines if a truck is approaching a destination to send ETA alerts.
     */
    public static boolean isApproaching(double truckLat, double truckLng, double targetLat, double targetLng) {
        float[] results = new float[1];
        Location.distanceBetween(truckLat, truckLng, targetLat, targetLng, results);
        // Alert if within 50 miles (approx 80km)
        return results[0] <= 80000;
    }
}
