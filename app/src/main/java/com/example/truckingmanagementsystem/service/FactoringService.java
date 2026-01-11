package com.example.truckingmanagementsystem.service;

import android.os.Handler;
import android.os.Looper;

import com.example.truckingmanagementsystem.data.local.entity.Invoice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Factoring Integration Service
 * Simulates API calls to major factoring companies (RTS, TAFS, Apex).
 * 
 * "Factoring" sells the invoice for immediate cash (minus ~3% fee).
 */
public class FactoringService {

    public interface FactoringCallback {
        void onSuccess(String status, double amountFunded);

        void onError(String error);
    }

    public static void submitInvoice(Invoice invoice, FactoringCallback callback) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                // Simulate API Network Delay
                Thread.sleep(2000);

                // Simulate Approval Logic
                // In production, this POSTs JSON to https://api.rtsfinancial.com/v1/submit
                boolean approved = invoice.getTotalAmount() < 10000; // Auto-approve small invoices

                handler.post(() -> {
                    if (approved) {
                        double fee = invoice.getTotalAmount() * 0.03; // 3% fee
                        double funded = invoice.getTotalAmount() - fee;
                        callback.onSuccess("APPROVED (RTS Financial)", funded);
                    } else {
                        callback.onError("PENDING MANUAL REVIEW (Credit Check)");
                    }
                });

            } catch (InterruptedException e) {
                handler.post(() -> callback.onError("Network Error"));
            }
        });
    }
}
