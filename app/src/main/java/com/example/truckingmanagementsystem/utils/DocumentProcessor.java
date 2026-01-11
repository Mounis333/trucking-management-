package com.example.truckingmanagementsystem.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Intelligent Document Processor
 * Uses Regex to extract structured data from OCR text blobus.
 */
public class DocumentProcessor {

    public static class ExtractedData {
        public String date;
        public Double amount;
        public String invoiceNumber;
        public String vendorName;
    }

    public static ExtractedData processText(String ocrText) {
        ExtractedData data = new ExtractedData();

        // 1. Extract AMOUNT (e.g., $1,234.56 or 123.45)
        // Look for dollar sign or just decimal numbers near "Total"
        Pattern amountPattern = Pattern.compile("\\$?\\s?(\\d{1,3}(?:,\\d{3})*\\.\\d{2})");
        Matcher amountMatcher = amountPattern.matcher(ocrText);
        if (amountMatcher.find()) {
            try {
                String cleanAmount = amountMatcher.group(1).replace(",", "");
                data.amount = Double.parseDouble(cleanAmount);
            } catch (Exception e) {
                // Ignore parse error
            }
        }

        // 2. Extract DATE (e.g., 12/31/2023 or 2023-12-31)
        Pattern datePattern = Pattern.compile("(\\d{1,2}[/-]\\d{1,2}[/-]\\d{2,4})");
        Matcher dateMatcher = datePattern.matcher(ocrText);
        if (dateMatcher.find()) {
            data.date = dateMatcher.group(1);
        }

        // 3. Extract INVOICE NUMBER (e.g., Inv# 12345 or Invoice: 5555)
        Pattern invoicePattern = Pattern.compile("(?i)(?:inv|invoice|#)\\s*[:.]?\\s*([A-Z0-9-]{3,})");
        Matcher invoiceMatcher = invoicePattern.matcher(ocrText);
        if (invoiceMatcher.find()) {
            data.invoiceNumber = invoiceMatcher.group(1);
        }

        return data;
    }
}
