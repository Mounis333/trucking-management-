package com.example.truckingmanagementsystem.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * IFTA (International Fuel Tax Agreement) Calculator
 * Automatically calculates fuel tax liability by state based on mileage and
 * fuel purchases.
 * 
 * Industrial Note: Rates change quarterly. In a real app, these would come from
 * an API.
 */
public class IftaCalculator {

    // Q1 2024 Tax Rates (Example values) - Tax per Gallon
    private static final Map<String, Double> STATE_TAX_RATES = new HashMap<>();

    static {
        STATE_TAX_RATES.put("TX", 0.20);
        STATE_TAX_RATES.put("CA", 0.79); // High tax state
        STATE_TAX_RATES.put("OK", 0.19);
        STATE_TAX_RATES.put("NM", 0.26);
        STATE_TAX_RATES.put("AZ", 0.26);
    }

    /**
     * Calculates tax owed or credit for a specific state.
     * 
     * @param stateCode            State (e.g., "TX")
     * @param milesDriven          Total miles driven in that state
     * @param fuelPurchasedGallons Total fuel bought in that state (tax paid at
     *                             pump)
     * @param fleetMpg             Average Fleet MPG (used to calculate taxable
     *                             gallons)
     * @return Net Tax Due (Positive = You Owe, Negative = Refund)
     */
    public static double calculateTaxLiability(String stateCode, double milesDriven, double fuelPurchasedGallons,
            double fleetMpg) {
        if (!STATE_TAX_RATES.containsKey(stateCode))
            return 0.0;

        double taxRate = STATE_TAX_RATES.get(stateCode);

        // 1. Calculate Taxable Gallons (Fuel consumed in that state)
        double taxableGallons = milesDriven / fleetMpg;

        // 2. Calculate Tax Liability (What you SHOULD have paid)
        double taxLiability = taxableGallons * taxRate;

        // 3. Calculate Tax Paid (What you ALREADY paid at pump)
        double taxPaid = fuelPurchasedGallons * taxRate;

        // 4. Net Due (Liability - Paid)
        return taxLiability - taxPaid;
    }

    public static double getQuarterlyEstimate(Map<String, Double> stateMiles, Map<String, Double> stateFuel,
            double avgMpg) {
        double totalDue = 0;

        for (String state : stateMiles.keySet()) {
            double miles = stateMiles.get(state);
            double fuel = stateFuel.containsKey(state) ? stateFuel.get(state) : 0.0;

            totalDue += calculateTaxLiability(state, miles, fuel, avgMpg);
        }

        return totalDue;
    }
}
