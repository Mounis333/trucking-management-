package com.example.truckingmanagementsystem.utils;

import com.example.truckingmanagementsystem.data.local.entity.HosLog;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Hours of Service (HOS) Compliance Engine
 * Enforces FMCSA regulations:
 * - 11 Hour Driving Limit
 * - 14 Hour On-Duty Limit
 * - 70 Hour / 8 Day Cycle
 * - 30 Minute Break Requirement
 */
public class HosEngine {

    // Regulatory Constants (in minutes)
    public static final int LIMIT_DRIVING_DAILY = 11 * 60; // 660 mins
    public static final int LIMIT_ON_DUTY_DAILY = 14 * 60; // 840 mins
    public static final int LIMIT_CYCLE_TELE = 70 * 60; // 4200 mins

    /**
     * Calculates remaining drive time for the day.
     */
    public static long calculateSafeDriveTime(List<HosLog> logsToday) {
        long drivingMinutes = 0;

        for (HosLog log : logsToday) {
            if ("DRIVING".equals(log.getStatus())) {
                drivingMinutes += log.getDurationMinutes();
            }
        }

        return Math.max(0, LIMIT_DRIVING_DAILY - drivingMinutes);
    }

    /**
     * Checks if a violation has occurred.
     */
    public static String checkCompliance(List<HosLog> logsToday, List<HosLog> logsCycle) {
        long driving = 0;
        long onDuty = 0;

        // Check Daily Limits
        for (HosLog log : logsToday) {
            if ("DRIVING".equals(log.getStatus()))
                driving += log.getDurationMinutes();
            if (!"OFF_DUTY".equals(log.getStatus()) && !"SLEEPER".equals(log.getStatus())) {
                onDuty += log.getDurationMinutes();
            }
        }

        if (driving > LIMIT_DRIVING_DAILY)
            return "VIOLATION: 11-Hour Rule Exceeded";
        if (onDuty > LIMIT_ON_DUTY_DAILY)
            return "VIOLATION: 14-Hour Rule Exceeded";

        // Check Cycle Limits (Simplified)
        long cycleOnDuty = 0;
        for (HosLog log : logsCycle) {
            if (!"OFF_DUTY".equals(log.getStatus()) && !"SLEEPER".equals(log.getStatus())) {
                cycleOnDuty += log.getDurationMinutes();
            }
        }

        if (cycleOnDuty > LIMIT_CYCLE_TELE)
            return "VIOLATION: 70-Hour Cycle Exceeded";

        return "COMPLIANT";
    }

    /**
     * Auto-detects if a break is required.
     * US Rule: Must take 30min break after 8 hours of driving.
     */
    public static boolean isBreakRequired(long continuousDriveTimeMinutes) {
        return continuousDriveTimeMinutes >= (8 * 60);
    }
}
