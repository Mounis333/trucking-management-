package com.example.truckingmanagementsystem.utils;

import com.example.truckingmanagementsystem.data.local.entity.Truck;

import java.util.ArrayList;
import java.util.List;

/**
 * Predictive Maintenance Engine
 * Analyzes fleet data to predict and schedule vehicle service.
 */
public class MaintenanceScheduler {

    private static final double SERVICE_INTERVAL_MILES = 15000.0;

    /**
     * Calculates the next service due mileage for a truck.
     */
    public static double calculateNextService(double lastServiceMiles) {
        return lastServiceMiles + SERVICE_INTERVAL_MILES;
    }

    /**
     * Scans the fleet and returns a list of trucks requiring immediate attention.
     */
    public static List<Truck> getCriticalMaintenanceList(List<Truck> fleet) {
        List<Truck> criticalTrucks = new ArrayList<>();

        for (Truck truck : fleet) {
            // Update the 'Next Due' if it wasn't set (Initialization logic)
            if (truck.getNextServiceDueMileage() == 0) {
                truck.setNextServiceDueMileage(calculateNextService(truck.getLastServiceMileage()));
            }

            if (truck.getMaintenanceUrgencyLevel() >= 1) { // Warning or Critical
                criticalTrucks.add(truck);
            }
        }
        return criticalTrucks;
    }

    /**
     * Returns a recommended action message.
     */
    public static String getRecommendation(Truck truck) {
        double milesOver = truck.getCurrentMileage() - truck.getNextServiceDueMileage();

        if (milesOver > 0) {
            return "URGENT: Service overdue by " + (int) milesOver + " miles. Schedule immediately to avoid breakdown.";
        } else if (milesOver > -1000) {
            return "WARNING: Service due in " + (int) Math.abs(milesOver) + " miles. Pre-book mechanic.";
        } else {
            return "Healthy: " + (int) Math.abs(milesOver) + " miles until next service.";
        }
    }
}
