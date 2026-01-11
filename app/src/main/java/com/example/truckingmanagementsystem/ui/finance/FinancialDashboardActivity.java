package com.example.truckingmanagementsystem.ui.finance;

import android.os.Bundle;
import android.widget.Toast;

import com.example.truckingmanagementsystem.data.local.entity.Invoice;
import com.example.truckingmanagementsystem.databinding.ActivityFinancialDashboardBinding;
import com.example.truckingmanagementsystem.service.FactoringService;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.utils.IftaCalculator;

import java.util.HashMap;
import java.util.Map;

public class FinancialDashboardActivity extends BaseActivity {

    private ActivityFinancialDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFinancialDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup Toolbar manually if needed, or hide it
        // getSupportActionBar().hide();

        setupClickListeners();
        calculateDemoIfta();
    }

    private void setupClickListeners() {
        binding.cardNewInvoice.setOnClickListener(v -> {
            Toast.makeText(this, "New Invoice Wizard", Toast.LENGTH_SHORT).show();
            // Intent to CreateInvoiceActivity
        });

        binding.cardExpenses.setOnClickListener(v -> {
            Toast.makeText(this, "Log Expense Wizard", Toast.LENGTH_SHORT).show();
        });

        binding.cardFactoring.setOnClickListener(v -> {
            submitDemoFactoring();
        });

        binding.cardPayroll.setOnClickListener(v -> {
            Toast.makeText(this, "Calculating Payroll...", Toast.LENGTH_SHORT).show();
        });
    }

    private void submitDemoFactoring() {
        Toast.makeText(this, "Submitting to RTS Financial...", Toast.LENGTH_SHORT).show();

        Invoice demoInvoice = new Invoice();
        demoInvoice.setTotalAmount(4500.00);

        FactoringService.submitInvoice(demoInvoice, new FactoringService.FactoringCallback() {
            @Override
            public void onSuccess(String status, double amountFunded) {
                Toast.makeText(FinancialDashboardActivity.this, status + "\nFunded: $" + amountFunded,
                        Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(FinancialDashboardActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void calculateDemoIfta() {
        // Simulate some state mileage
        Map<String, Double> miles = new HashMap<>();
        miles.put("TX", 4500.0);
        miles.put("OK", 1200.0);

        Map<String, Double> fuel = new HashMap<>();
        fuel.put("TX", 600.0); // Bought 600 gal in TX
        fuel.put("OK", 50.0); // Bought 50 gal in OK

        double estimatedDue = IftaCalculator.getQuarterlyEstimate(miles, fuel, 6.5);

        binding.tvIftaDue.setText(String.format("$%.2f", estimatedDue));
    }
}
