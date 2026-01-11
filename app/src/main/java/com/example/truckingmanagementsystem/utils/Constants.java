package com.example.truckingmanagementsystem.utils;

/**
 * Application-wide constants
 */
public class Constants {

    // Shared Preferences
    public static final String PREF_NAME = "truckpro_prefs";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_ROLE = "user_role";
    public static final String KEY_USER_NAME = "user_name";
    public static final String KEY_USER_EMAIL = "user_email";
    public static final String KEY_IS_LOGGED_IN = "is_logged_in";
    public static final String KEY_AUTH_TOKEN = "auth_token";
    public static final String KEY_REMEMBER_ME = "remember_me";
    public static final String KEY_BIOMETRIC_ENABLED = "biometric_enabled";
    public static final String KEY_THEME_MODE = "theme_mode";

    // User Roles
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_DISPATCHER = "dispatcher";
    public static final String ROLE_DRIVER = "driver";
    public static final String ROLE_ACCOUNTANT = "accountant";

    // Load Status
    public static final String LOAD_STATUS_CREATED = "Created";
    public static final String LOAD_STATUS_ASSIGNED = "Assigned";
    public static final String LOAD_STATUS_DISPATCHED = "Dispatched";
    public static final String LOAD_STATUS_PICKED_UP = "Picked Up";
    public static final String LOAD_STATUS_IN_TRANSIT = "In Transit";
    public static final String LOAD_STATUS_DELIVERED = "Delivered";
    public static final String LOAD_STATUS_COMPLETED = "Completed";
    public static final String LOAD_STATUS_CANCELLED = "Cancelled";

    // Truck Status
    public static final String TRUCK_STATUS_AVAILABLE = "Available";
    public static final String TRUCK_STATUS_ON_TRIP = "On Trip";
    public static final String TRUCK_STATUS_MAINTENANCE = "Maintenance";
    public static final String TRUCK_STATUS_OUT_OF_SERVICE = "Out of Service";

    // Driver Status
    public static final String DRIVER_STATUS_AVAILABLE = "Available";
    public static final String DRIVER_STATUS_ON_DUTY = "On Duty";
    public static final String DRIVER_STATUS_DRIVING = "Driving";
    public static final String DRIVER_STATUS_OFF_DUTY = "Off Duty";
    public static final String DRIVER_STATUS_SLEEPER = "Sleeper";

    // HOS Status Codes (for internal logic/engine)
    public static final String HOS_STATUS_OFF_DUTY = "OFF_DUTY";
    public static final String HOS_STATUS_SLEEPER = "SLEEPER";
    public static final String HOS_STATUS_DRIVING = "DRIVING";
    public static final String HOS_STATUS_ON_DUTY = "ON_DUTY";

    // Trailer Types
    public static final String TRAILER_DRY_VAN = "Dry Van";
    public static final String TRAILER_REEFER = "Reefer";
    public static final String TRAILER_FLATBED = "Flatbed";
    public static final String TRAILER_STEP_DECK = "Step Deck";
    public static final String TRAILER_TANKER = "Tanker";
    public static final String TRAILER_LOWBOY = "Lowboy";

    // DOT/HOS Constants (FMCSA Rules)
    public static final int MAX_DRIVING_HOURS = 11; // 11 hours driving
    public static final int MAX_ON_DUTY_HOURS = 14; // 14 hours on-duty window
    public static final int REQUIRED_REST_HOURS = 10; // 10 hours off-duty
    public static final int WEEKLY_HOURS_LIMIT = 70; // 70 hours in 8 days
    public static final int BREAK_REQUIRED_AFTER = 8; // 30-min break after 8 hours

    // Document Types
    public static final String DOC_TYPE_BOL = "Bill of Lading";
    public static final String DOC_TYPE_POD = "Proof of Delivery";
    public static final String DOC_TYPE_RATE_CON = "Rate Confirmation";
    public static final String DOC_TYPE_CDL = "CDL License";
    public static final String DOC_TYPE_MEDICAL = "Medical Certificate";
    public static final String DOC_TYPE_INSURANCE = "Insurance";
    public static final String DOC_TYPE_REGISTRATION = "Registration";

    // API Endpoints (placeholder - adjust based on backend)
    public static final String BASE_URL = "http://10.0.2.2:5000/api/";

    // Date Formats
    public static final String DATE_FORMAT = "MM/dd/yyyy";
    public static final String TIME_FORMAT = "HH:mm";
    public static final String DATETIME_FORMAT = "MM/dd/yyyy HH:mm";

    // Intent Extras
    public static final String EXTRA_TRUCK_ID = "truck_id";
    public static final String EXTRA_DRIVER_ID = "driver_id";
    public static final String EXTRA_LOAD_ID = "load_id";
    public static final String EXTRA_CUSTOMER_ID = "customer_id";
    public static final String EXTRA_INVOICE_ID = "invoice_id";

    // Request Codes
    public static final int REQUEST_LOCATION_PERMISSION = 1001;
    public static final int REQUEST_CAMERA_PERMISSION = 1002;
    public static final int REQUEST_STORAGE_PERMISSION = 1003;
    public static final int REQUEST_PICK_IMAGE = 1004;
    public static final int REQUEST_CAPTURE_IMAGE = 1005;

    // Firestore Collections
    public static final String COLLECTION_USERS = "users";
    public static final String COLLECTION_TRUCKS = "trucks";
    public static final String COLLECTION_DRIVERS = "drivers";
    public static final String COLLECTION_TRAILERS = "trailers";
    public static final String COLLECTION_LOADS = "loads";
    public static final String COLLECTION_CUSTOMERS = "customers";
    public static final String COLLECTION_BROKERS = "brokers";
    public static final String COLLECTION_INVOICES = "invoices";
    public static final String COLLECTION_EXPENSES = "expenses";
    public static final String COLLECTION_MAINTENANCE = "maintenance";
    public static final String COLLECTION_HOS_LOGS = "hos_logs";
    public static final String COLLECTION_INSPECTIONS = "inspections";
    public static final String COLLECTION_MESSAGES = "messages";
    public static final String COLLECTION_NOTIFICATIONS = "notifications";
}
