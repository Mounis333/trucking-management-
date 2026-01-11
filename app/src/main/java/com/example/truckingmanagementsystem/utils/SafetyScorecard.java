package com.example.truckingmanagementsystem.utils;

import java.util.Random;

/**
 * Driver Safety Scorecard Engine
 * Uses Gamification to score drivers (0-100) based on critical events.
 * 
 * Score Formula: 100 - (HardBrakes * 3) - (Speeding > 10mph * 5) - (Late
 * Deliveries * 10)
 */
public class SafetyScorecard {

    public static class DriverStats {
        public int hardBrakingEvents;
        public int speedingEvents;
        public int lateDeliveries;
        public int totalMiles;

        public DriverStats(int hard, int speed, int late, int miles) {
            this.hardBrakingEvents = hard;
            this.speedingEvents = speed;
            this.lateDeliveries = late;
            this.totalMiles = miles;
        }
    }

    public static int calculateScore(DriverStats stats) {
        int score = 100;

        score -= (stats.hardBrakingEvents * 2);
        score -= (stats.speedingEvents * 5); // Huge penalty for speeding
        score -= (stats.lateDeliveries * 10);

        return Math.max(0, score); // Can't be negative
    }

    public static String getGrade(int score) {
        if (score >= 90)
            return "A (Excellent)";
        if (score >= 80)
            return "B (Good)";
        if (score >= 70)
            return "C (Average)";
        if (score >= 60)
            return "D (Risk)";
        return "F (Critical Risk)";
    }

    // For Demo: Generate random stats for UI
    public static DriverStats generateRandomStats() {
        Random r = new Random();
        return new DriverStats(r.nextInt(5), r.nextInt(3), r.nextInt(1), 2500);
    }
}
