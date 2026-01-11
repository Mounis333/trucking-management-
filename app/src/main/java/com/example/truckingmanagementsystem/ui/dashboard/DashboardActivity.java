package com.example.truckingmanagementsystem.ui.dashboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.database.TruckProDatabase;
import com.example.truckingmanagementsystem.databinding.ActivityDashboardBinding;
import com.example.truckingmanagementsystem.ui.auth.LoginActivity;
import com.example.truckingmanagementsystem.ui.compliance.ComplianceOverviewActivity;
import com.example.truckingmanagementsystem.ui.customers.CustomerListActivity;
import com.example.truckingmanagementsystem.ui.dispatch.LoadListActivity;
import com.example.truckingmanagementsystem.ui.finance.InvoiceListActivity;
import com.example.truckingmanagementsystem.ui.fleet.DriverListActivity;
import com.example.truckingmanagementsystem.ui.fleet.TruckListActivity;
import com.example.truckingmanagementsystem.ui.fleet.TrailerListActivity;
import com.example.truckingmanagementsystem.ui.messages.MessagesActivity;
import com.example.truckingmanagementsystem.ui.reports.ReportsActivity;
import com.example.truckingmanagementsystem.ui.settings.SettingsActivity;
import com.example.truckingmanagementsystem.ui.tracking.LiveTrackingActivity;
import com.example.truckingmanagementsystem.utils.Constants;
import com.example.truckingmanagementsystem.utils.SessionManager;
import com.example.truckingmanagementsystem.utils.Utils;
import com.google.android.material.navigation.NavigationView;

/**
 * Main Dashboard Activity with role-based views
 */
public class DashboardActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private ActivityDashboardBinding binding;
    private SessionManager sessionManager;
    private TruckProDatabase database;
    private ActionBarDrawerToggle drawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sessionManager = new SessionManager(this);
        database = TruckProDatabase.getInstance(this);

        setupToolbar();
        setupNavigationDrawer();
        setupBottomNavigation();
        setupDashboardCards();
        setupQuickActions();
        loadDashboardData();
    }

    private void setupToolbar() {
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("");
        }

        // Greeting text
        binding.tvGreeting.setText(getString(R.string.welcome_back));
        binding.tvUserName.setText(sessionManager.getUserName());
        binding.tvUserRole.setText(capitalizeFirst(sessionManager.getUserRole()));
    }

    private void setupNavigationDrawer() {
        drawerToggle = new ActionBarDrawerToggle(
                this, binding.drawerLayout, binding.toolbar,
                R.string.nav_dashboard, R.string.nav_dashboard);
        binding.drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        binding.navView.setNavigationItemSelectedListener(this);

        // Setup nav header
        View headerView = binding.navView.getHeaderView(0);
        TextView tvNavName = headerView.findViewById(R.id.tvNavUserName);
        TextView tvNavEmail = headerView.findViewById(R.id.tvNavUserEmail);
        TextView tvNavRole = headerView.findViewById(R.id.tvNavUserRole);

        tvNavName.setText(sessionManager.getUserName());
        tvNavEmail.setText(sessionManager.getUserEmail());
        tvNavRole.setText(capitalizeFirst(sessionManager.getUserRole()));

        // Hide menu items based on role
        updateNavigationMenuForRole();
    }

    private void updateNavigationMenuForRole() {
        Menu menu = binding.navView.getMenu();
        String role = sessionManager.getUserRole();

        // Drivers can only see limited options
        if (Constants.ROLE_DRIVER.equals(role)) {
            menu.findItem(R.id.nav_customers).setVisible(false);
            menu.findItem(R.id.nav_invoices).setVisible(false);
            menu.findItem(R.id.nav_reports).setVisible(false);
        }

        // Accountants have limited fleet access
        if (Constants.ROLE_ACCOUNTANT.equals(role)) {
            menu.findItem(R.id.nav_tracking).setVisible(false);
            menu.findItem(R.id.nav_compliance).setVisible(false);
        }
    }

    private void setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_bottom_dashboard) {
                // Already on dashboard
                return true;
            } else if (itemId == R.id.nav_bottom_dispatch) {
                startActivity(new Intent(this, LoadListActivity.class));
                return true;
            } else if (itemId == R.id.nav_bottom_fleet) {
                startActivity(new Intent(this, TruckListActivity.class));
                return true;
            } else if (itemId == R.id.nav_bottom_tracking) {
                startActivity(new Intent(this, LiveTrackingActivity.class));
                return true;
            } else if (itemId == R.id.nav_bottom_more) {
                binding.drawerLayout.openDrawer(GravityCompat.START);
                return true;
            }
            return false;
        });
    }

    private void setupDashboardCards() {
        // Card clicks
        binding.cardTrucks.setOnClickListener(v -> startActivity(new Intent(this, TruckListActivity.class)));

        binding.cardDrivers.setOnClickListener(v -> startActivity(new Intent(this, DriverListActivity.class)));

        binding.cardLoads.setOnClickListener(v -> startActivity(new Intent(this, LoadListActivity.class)));

        binding.cardRevenue.setOnClickListener(v -> startActivity(new Intent(this, ReportsActivity.class)));
    }

    private void setupQuickActions() {
        binding.btnNewLoad.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoadListActivity.class);
            intent.putExtra("action", "add");
            startActivity(intent);
        });

        binding.btnTrackFleet.setOnClickListener(v -> startActivity(new Intent(this, LiveTrackingActivity.class)));

        binding.btnViewReports.setOnClickListener(v -> startActivity(new Intent(this, ReportsActivity.class)));
    }

    private void loadDashboardData() {
        // Load statistics in background
        new Thread(() -> {
            int truckCount = database.truckDao().getActiveTruckCount();
            int driverCount = database.driverDao().getActiveDriverCount();
            int activeLoads = database.loadDao().getLoadCountByStatus(Constants.LOAD_STATUS_IN_TRANSIT);

            // Get today's revenue
            long todayStart = getTodayStartMillis();
            long todayEnd = System.currentTimeMillis();
            double todayRevenue = database.loadDao().getTotalRevenueInRange(todayStart, todayEnd);

            runOnUiThread(() -> {
                binding.tvTruckCount.setText(String.valueOf(truckCount));
                binding.tvDriverCount.setText(String.valueOf(driverCount));
                binding.tvActiveLoads.setText(String.valueOf(activeLoads));
                binding.tvTodayRevenue.setText(Utils.formatCurrency(todayRevenue));
            });
        }).start();

        // Insert demo data if needed
        insertDemoData();
    }

    private long getTodayStartMillis() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.set(java.util.Calendar.HOUR_OF_DAY, 0);
        cal.set(java.util.Calendar.MINUTE, 0);
        cal.set(java.util.Calendar.SECOND, 0);
        cal.set(java.util.Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    private void insertDemoData() {
        new Thread(() -> {
            if (database.truckDao().getActiveTruckCount() == 0) {
                insertDemoTrucks();
            }
            if (database.driverDao().getActiveDriverCount() == 0) {
                insertDemoDrivers();
            }
            if (database.customerDao().getActiveCustomerCount() == 0) {
                insertDemoCustomers();
            }
            if (database.loadDao().getTotalLoadCount() == 0) {
                insertDemoLoads();
            }

            // Reload stats after demo data
            runOnUiThread(this::loadDashboardData);
        }).start();
    }

    private void insertDemoTrucks() {
        long now = System.currentTimeMillis();

        com.example.truckingmanagementsystem.data.local.entity.Truck t1 = new com.example.truckingmanagementsystem.data.local.entity.Truck();
        t1.setId("TRK001");
        t1.setUnitNumber("101");
        t1.setMake("Freightliner");
        t1.setModel("Cascadia");
        t1.setYear(2022);
        t1.setVin("1FUJGBDV7CLBP1234");
        t1.setLicensePlate("TRK-1234");
        t1.setLicenseState("TX");
        t1.setStatus(Constants.TRUCK_STATUS_AVAILABLE);
        t1.setCurrentMileage(125000);
        t1.setActive(true);
        t1.setCreatedAt(now);
        t1.setUpdatedAt(now);
        database.truckDao().insert(t1);

        com.example.truckingmanagementsystem.data.local.entity.Truck t2 = new com.example.truckingmanagementsystem.data.local.entity.Truck();
        t2.setId("TRK002");
        t2.setUnitNumber("102");
        t2.setMake("Peterbilt");
        t2.setModel("579");
        t2.setYear(2023);
        t2.setVin("1XPWD40X1ED123456");
        t2.setLicensePlate("TRK-5678");
        t2.setLicenseState("TX");
        t2.setStatus(Constants.TRUCK_STATUS_ON_TRIP);
        t2.setCurrentMileage(85000);
        t2.setActive(true);
        t2.setCreatedAt(now);
        t2.setUpdatedAt(now);
        database.truckDao().insert(t2);

        com.example.truckingmanagementsystem.data.local.entity.Truck t3 = new com.example.truckingmanagementsystem.data.local.entity.Truck();
        t3.setId("TRK003");
        t3.setUnitNumber("103");
        t3.setMake("Kenworth");
        t3.setModel("T680");
        t3.setYear(2021);
        t3.setVin("1XKYD49X5KJ987654");
        t3.setLicensePlate("TRK-9012");
        t3.setLicenseState("CA");
        t3.setStatus(Constants.TRUCK_STATUS_MAINTENANCE);
        t3.setCurrentMileage(210000);
        t3.setActive(true);
        t3.setCreatedAt(now);
        t3.setUpdatedAt(now);
        database.truckDao().insert(t3);
    }

    private void insertDemoDrivers() {
        long now = System.currentTimeMillis();

        com.example.truckingmanagementsystem.data.local.entity.Driver d1 = new com.example.truckingmanagementsystem.data.local.entity.Driver();
        d1.setId("DRV001");
        d1.setFirstName("John");
        d1.setLastName("Smith");
        d1.setEmail("john.smith@truckpro.com");
        d1.setPhone("5551234567");
        d1.setCdlNumber("CDL123456789");
        d1.setCdlClass("A");
        d1.setCdlState("TX");
        d1.setStatus(Constants.DRIVER_STATUS_AVAILABLE);
        d1.setHoursAvailable(11);
        d1.setActive(true);
        d1.setCreatedAt(now);
        d1.setUpdatedAt(now);
        database.driverDao().insert(d1);

        com.example.truckingmanagementsystem.data.local.entity.Driver d2 = new com.example.truckingmanagementsystem.data.local.entity.Driver();
        d2.setId("DRV002");
        d2.setFirstName("Mike");
        d2.setLastName("Johnson");
        d2.setEmail("mike.johnson@truckpro.com");
        d2.setPhone("5559876543");
        d2.setCdlNumber("CDL987654321");
        d2.setCdlClass("A");
        d2.setCdlState("TX");
        d2.setStatus(Constants.DRIVER_STATUS_DRIVING);
        d2.setHoursAvailable(6.5);
        d2.setAssignedTruckId("TRK002");
        d2.setActive(true);
        d2.setCreatedAt(now);
        d2.setUpdatedAt(now);
        database.driverDao().insert(d2);
    }

    private void insertDemoCustomers() {
        long now = System.currentTimeMillis();

        com.example.truckingmanagementsystem.data.local.entity.Customer c1 = new com.example.truckingmanagementsystem.data.local.entity.Customer();
        c1.setId("CUST001");
        c1.setCompanyName("ABC Logistics");
        c1.setType("Broker");
        c1.setContactName("Sarah Johnson");
        c1.setContactEmail("sarah@abclogistics.com");
        c1.setContactPhone("5552223333");
        c1.setCity("Dallas");
        c1.setState("TX");
        c1.setPaymentTerms(30);
        c1.setActive(true);
        c1.setCreatedAt(now);
        c1.setUpdatedAt(now);
        database.customerDao().insert(c1);

        com.example.truckingmanagementsystem.data.local.entity.Customer c2 = new com.example.truckingmanagementsystem.data.local.entity.Customer();
        c2.setId("CUST002");
        c2.setCompanyName("XYZ Distribution");
        c2.setType("Shipper");
        c2.setContactName("Bob Williams");
        c2.setContactEmail("bob@xyzdist.com");
        c2.setContactPhone("5554445555");
        c2.setCity("Houston");
        c2.setState("TX");
        c2.setPaymentTerms(15);
        c2.setActive(true);
        c2.setCreatedAt(now);
        c2.setUpdatedAt(now);
        database.customerDao().insert(c2);
    }

    private void insertDemoLoads() {
        long now = System.currentTimeMillis();

        com.example.truckingmanagementsystem.data.local.entity.Load l1 = new com.example.truckingmanagementsystem.data.local.entity.Load();
        l1.setId("LOAD001");
        l1.setLoadNumber("LD-2025-001");
        l1.setCustomerId("CUST001");
        l1.setCustomerName("ABC Logistics");
        l1.setPickupCity("Dallas");
        l1.setPickupState("TX");
        l1.setDeliveryCity("Los Angeles");
        l1.setDeliveryState("CA");
        l1.setCommodity("Electronics");
        l1.setWeight(42000);
        l1.setTotalMiles(1440);
        l1.setRate(3600);
        l1.setRatePerMile(2.50);
        l1.setStatus(Constants.LOAD_STATUS_IN_TRANSIT);
        l1.setAssignedDriverId("DRV002");
        l1.setAssignedTruckId("TRK002");
        l1.setPickupDate(now - 86400000); // Yesterday
        l1.setDeliveryDate(now + 86400000); // Tomorrow
        l1.setActive(true);
        l1.setCreatedAt(now);
        l1.setUpdatedAt(now);
        database.loadDao().insert(l1);

        com.example.truckingmanagementsystem.data.local.entity.Load l2 = new com.example.truckingmanagementsystem.data.local.entity.Load();
        l2.setId("LOAD002");
        l2.setLoadNumber("LD-2025-002");
        l2.setCustomerId("CUST002");
        l2.setCustomerName("XYZ Distribution");
        l2.setPickupCity("Houston");
        l2.setPickupState("TX");
        l2.setDeliveryCity("Chicago");
        l2.setDeliveryState("IL");
        l2.setCommodity("Auto Parts");
        l2.setWeight(38000);
        l2.setTotalMiles(1090);
        l2.setRate(2725);
        l2.setRatePerMile(2.50);
        l2.setStatus(Constants.LOAD_STATUS_CREATED);
        l2.setPickupDate(now + 86400000); // Tomorrow
        l2.setDeliveryDate(now + 259200000); // 3 days
        l2.setActive(true);
        l2.setCreatedAt(now);
        l2.setUpdatedAt(now);
        database.loadDao().insert(l2);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.nav_dashboard) {
            // Already here
        } else if (itemId == R.id.nav_trucks) {
            startActivity(new Intent(this, TruckListActivity.class));
        } else if (itemId == R.id.nav_drivers) {
            startActivity(new Intent(this, DriverListActivity.class));
        } else if (itemId == R.id.nav_trailers) {
            startActivity(new Intent(this, TrailerListActivity.class));
        } else if (itemId == R.id.nav_loads) {
            startActivity(new Intent(this, LoadListActivity.class));
        } else if (itemId == R.id.nav_tracking) {
            startActivity(new Intent(this, LiveTrackingActivity.class));
        } else if (itemId == R.id.nav_compliance) {
            startActivity(new Intent(this, ComplianceOverviewActivity.class));
        } else if (itemId == R.id.nav_customers) {
            startActivity(new Intent(this, CustomerListActivity.class));
        } else if (itemId == R.id.nav_invoices) {
            startActivity(new Intent(this, InvoiceListActivity.class));
        } else if (itemId == R.id.nav_reports) {
            startActivity(new Intent(this, ReportsActivity.class));
        } else if (itemId == R.id.nav_messages) {
            startActivity(new Intent(this, MessagesActivity.class));
        } else if (itemId == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (itemId == R.id.nav_logout) {
            showLogoutDialog();
        }

        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(getString(R.string.logout))
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    sessionManager.logout();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton(getString(R.string.no), null)
                .show();
    }

    private String capitalizeFirst(String text) {
        if (text == null || text.isEmpty())
            return "";
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }

    @Override
    public void onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        binding.bottomNav.setSelectedItemId(R.id.nav_bottom_dashboard);
        loadDashboardData();
    }
}
