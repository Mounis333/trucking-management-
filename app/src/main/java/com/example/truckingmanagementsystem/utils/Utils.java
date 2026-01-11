package com.example.truckingmanagementsystem.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import android.view.View;

import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/**
 * Utility helper methods
 */
public class Utils {

    // Email validation
    public static boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    // Phone validation (US format)
    public static boolean isValidPhone(String phone) {
        if (TextUtils.isEmpty(phone))
            return false;
        String cleaned = phone.replaceAll("[^0-9]", "");
        return cleaned.length() == 10 || cleaned.length() == 11;
    }

    // Password validation (min 8 chars, 1 uppercase, 1 lowercase, 1 digit)
    public static boolean isValidPassword(String password) {
        if (TextUtils.isEmpty(password) || password.length() < 8)
            return false;
        Pattern pattern = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");
        return pattern.matcher(password).matches();
    }

    // Format currency (USD)
    public static String formatCurrency(double amount) {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.US);
        return format.format(amount);
    }

    // Format number with commas
    public static String formatNumber(int number) {
        NumberFormat format = NumberFormat.getNumberInstance(Locale.US);
        return format.format(number);
    }

    // Format miles
    public static String formatMiles(double miles) {
        return String.format(Locale.US, "%,.1f mi", miles);
    }

    // Format weight (lbs)
    public static String formatWeight(double weight) {
        return String.format(Locale.US, "%,.0f lbs", weight);
    }

    // Date formatting
    public static String formatDate(Date date) {
        if (date == null)
            return "";
        SimpleDateFormat sdf = new SimpleDateFormat(Constants.DATE_FORMAT, Locale.US);
        return sdf.format(date);
    }

    public static String formatDateTime(Date date) {
        if (date == null)
            return "";
        SimpleDateFormat sdf = new SimpleDateFormat(Constants.DATETIME_FORMAT, Locale.US);
        return sdf.format(date);
    }

    public static String formatTime(Date date) {
        if (date == null)
            return "";
        SimpleDateFormat sdf = new SimpleDateFormat(Constants.TIME_FORMAT, Locale.US);
        return sdf.format(date);
    }

    public static Date parseDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(Constants.DATE_FORMAT, Locale.US);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    // Get relative time string
    public static String getRelativeTime(Date date) {
        if (date == null)
            return "";
        long diffMs = System.currentTimeMillis() - date.getTime();
        long diffMins = TimeUnit.MILLISECONDS.toMinutes(diffMs);
        long diffHours = TimeUnit.MILLISECONDS.toHours(diffMs);
        long diffDays = TimeUnit.MILLISECONDS.toDays(diffMs);

        if (diffMins < 1)
            return "Just now";
        if (diffMins < 60)
            return diffMins + " min ago";
        if (diffHours < 24)
            return diffHours + " hr ago";
        if (diffDays < 7)
            return diffDays + " days ago";
        return formatDate(date);
    }

    // Check network connectivity
    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnected();
        }
        return false;
    }

    // Show toast
    public static void showToast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public static void showLongToast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
    }

    // Show snackbar
    public static void showSnackbar(View view, String message) {
        Snackbar.make(view, message, Snackbar.LENGTH_SHORT).show();
    }

    public static void showSnackbarWithAction(View view, String message,
            String actionText, View.OnClickListener listener) {
        Snackbar.make(view, message, Snackbar.LENGTH_LONG)
                .setAction(actionText, listener)
                .show();
    }

    // Generate random alphanumeric ID
    public static String generateId(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = (int) (chars.length() * Math.random());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }

    // Format phone number
    public static String formatPhoneNumber(String phone) {
        if (TextUtils.isEmpty(phone))
            return "";
        String cleaned = phone.replaceAll("[^0-9]", "");
        if (cleaned.length() == 10) {
            return String.format("(%s) %s-%s",
                    cleaned.substring(0, 3),
                    cleaned.substring(3, 6),
                    cleaned.substring(6));
        }
        return phone;
    }

    // Calculate ETA based on distance and average speed
    public static String calculateETA(double distanceMiles, double avgSpeedMph) {
        if (avgSpeedMph <= 0)
            return "N/A";
        double hours = distanceMiles / avgSpeedMph;
        int totalMins = (int) (hours * 60);
        int hrs = totalMins / 60;
        int mins = totalMins % 60;

        if (hrs > 0) {
            return String.format(Locale.US, "%d hr %d min", hrs, mins);
        }
        return String.format(Locale.US, "%d min", mins);
    }

    // Get status color resource
    public static int getStatusColor(String status) {
        if (Constants.LOAD_STATUS_COMPLETED.equals(status) ||
                Constants.TRUCK_STATUS_AVAILABLE.equals(status) ||
                Constants.DRIVER_STATUS_AVAILABLE.equals(status)) {
            return android.R.color.holo_green_dark;
        } else if (Constants.LOAD_STATUS_IN_TRANSIT.equals(status) ||
                Constants.TRUCK_STATUS_ON_TRIP.equals(status) ||
                Constants.DRIVER_STATUS_DRIVING.equals(status)) {
            return android.R.color.holo_blue_dark;
        } else if (Constants.LOAD_STATUS_CANCELLED.equals(status) ||
                Constants.TRUCK_STATUS_OUT_OF_SERVICE.equals(status)) {
            return android.R.color.holo_red_dark;
        } else if (Constants.TRUCK_STATUS_MAINTENANCE.equals(status)) {
            return android.R.color.holo_orange_dark;
        } else {
            return android.R.color.darker_gray;
        }
    }
}
