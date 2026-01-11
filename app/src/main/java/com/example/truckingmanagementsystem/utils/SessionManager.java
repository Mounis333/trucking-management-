package com.example.truckingmanagementsystem.utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Session Manager for handling user authentication state
 */
public class SessionManager {

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        prefs = context.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    /**
     * Create login session
     */
    public void createLoginSession(String odUserId, String userName, String userEmail, String role) {
        editor.putBoolean(Constants.KEY_IS_LOGGED_IN, true);
        editor.putString(Constants.KEY_USER_ID, odUserId);
        editor.putString(Constants.KEY_USER_NAME, userName);
        editor.putString(Constants.KEY_USER_EMAIL, userEmail);
        editor.putString(Constants.KEY_USER_ROLE, role);
        editor.apply();
    }

    /**
     * Set auth token
     */
    public void setAuthToken(String token) {
        editor.putString(Constants.KEY_AUTH_TOKEN, token);
        editor.apply();
    }

    /**
     * Get auth token
     */
    public String getAuthToken() {
        return prefs.getString(Constants.KEY_AUTH_TOKEN, null);
    }

    /**
     * Check login status
     */
    public boolean isLoggedIn() {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }

    /**
     * Get user ID
     */
    public String getUserId() {
        return prefs.getString(Constants.KEY_USER_ID, null);
    }

    /**
     * Get user name
     */
    public String getUserName() {
        return prefs.getString(Constants.KEY_USER_NAME, null);
    }

    /**
     * Get user email
     */
    public String getUserEmail() {
        return prefs.getString(Constants.KEY_USER_EMAIL, null);
    }

    /**
     * Get user role
     */
    public String getUserRole() {
        return prefs.getString(Constants.KEY_USER_ROLE, null);
    }

    /**
     * Check if user is admin
     */
    public boolean isAdmin() {
        return Constants.ROLE_ADMIN.equals(getUserRole());
    }

    /**
     * Check if user is dispatcher
     */
    public boolean isDispatcher() {
        return Constants.ROLE_DISPATCHER.equals(getUserRole());
    }

    /**
     * Check if user is driver
     */
    public boolean isDriver() {
        return Constants.ROLE_DRIVER.equals(getUserRole());
    }

    /**
     * Check if user is accountant
     */
    public boolean isAccountant() {
        return Constants.ROLE_ACCOUNTANT.equals(getUserRole());
    }

    /**
     * Set remember me preference
     */
    public void setRememberMe(boolean remember) {
        editor.putBoolean(Constants.KEY_REMEMBER_ME, remember);
        editor.apply();
    }

    /**
     * Get remember me preference
     */
    public boolean getRememberMe() {
        return prefs.getBoolean(Constants.KEY_REMEMBER_ME, false);
    }

    /**
     * Set biometric enabled
     */
    public void setBiometricEnabled(boolean enabled) {
        editor.putBoolean(Constants.KEY_BIOMETRIC_ENABLED, enabled);
        editor.apply();
    }

    /**
     * Check if biometric is enabled
     */
    public boolean isBiometricEnabled() {
        return prefs.getBoolean(Constants.KEY_BIOMETRIC_ENABLED, false);
    }

    /**
     * Set theme mode (0 = system, 1 = light, 2 = dark)
     */
    public void setThemeMode(int mode) {
        editor.putInt(Constants.KEY_THEME_MODE, mode);
        editor.apply();
    }

    /**
     * Get theme mode
     */
    public int getThemeMode() {
        return prefs.getInt(Constants.KEY_THEME_MODE, 0);
    }

    /**
     * Clear session (logout)
     */
    public void logout() {
        boolean biometricEnabled = isBiometricEnabled();
        int themeMode = getThemeMode();

        editor.clear();
        editor.putBoolean(Constants.KEY_BIOMETRIC_ENABLED, biometricEnabled);
        editor.putInt(Constants.KEY_THEME_MODE, themeMode);
        editor.apply();
    }
}
