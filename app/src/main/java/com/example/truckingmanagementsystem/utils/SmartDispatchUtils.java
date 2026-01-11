package com.example.truckingmanagementsystem.utils;

import android.location.Location;

import com.example.truckingmanagementsystem.data.local.entity.Driver;
import com.example.truckingmanagementsystem.data.local.entity.Load;
import com.example.truckingmanagementsystem.data.local.entity.Truck;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Intelligent Dispatch Algorithms
 * Matches loads to drivers/trucks based on efficiency, HOS, and location.
 */
public class SmartDispatchUtils {

    /**
     * Scores drivers based on suitability for a specific load.
     * Higher score = Better match.
     */
    public static List<Driver> recommendDriversForLoad(Load load, List<Driver> availableDrivers, List<Truck> trucks) {

        // Sort drivers by score (Descending)
        Collections.sort(availableDrivers, (d1, d2) -> {
            double score1 = calculateDriverScore(d1, load);
            double score2 = calculateDriverScore(d2, load);
            return Double.compare(score2, score1);
        });

        return availableDrivers;
    }

    private static double calculateDriverScore(Driver driver, Load load) {
        double score = 100.0;

        // 1. Hours of Service Check (Critical)
        // Estimate 50mph average. If load needs 500 miles, that's 10 hours.
        double estimatedHoursNeeded = load.getTotalMiles() / 50.0;
        if (driver.getHoursAvailable() < estimatedHoursNeeded) {
            score -= 50; // Heavy penalty if they can't finish it legally
        }

        // 2. CDL Class Match
        // Assuming Class A is required for all heavy loads
        if (!"A".equals(driver.getCdlClass())) {
            score -= 100; // Disqualify
        }

        // 3. Status
        if (!Constants.DRIVER_STATUS_AVAILABLE.equals(driver.getStatus())) {
            score -= 80;
        }

        // 4. Location Proximity (Simulated)
        // In real app, use driver.getCurrentLat/Lng vs load.getPickupLat/Lng
        // For now, we simulate a random proximity factor if we don't have real GPS

        return Math.max(0, score);
    }

    /**
     * Calculates great-circle distance between two points (Haversine formula)
     * Returns distance in Miles
     */
    public static double calculateDistanceMiles(double lat1, double lon1, double lat2, double lon2) {
        float[] results = new float[1];
        Location.distanceBetween(lat1, lon1, lat2, lon2, results);
        return results[0] * 0.000621371; // Convert meters to miles
    }
}
