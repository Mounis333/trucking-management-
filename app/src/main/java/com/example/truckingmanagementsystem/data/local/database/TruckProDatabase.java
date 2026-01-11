package com.example.truckingmanagementsystem.data.local.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.truckingmanagementsystem.data.local.dao.*;
import com.example.truckingmanagementsystem.data.local.entity.*;

/**
 * Room Database for TruckPro TMS
 */
@Database(entities = {
        User.class,
        Truck.class,
        Driver.class,
        Trailer.class,
        Load.class,
        Customer.class,
        Invoice.class,
        Expense.class,
        MaintenanceRecord.class,
        HosLog.class
}, version = 1, exportSchema = false)
public abstract class TruckProDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "truckpro_db";
    private static volatile TruckProDatabase instance;

    // DAOs
    public abstract UserDao userDao();

    public abstract TruckDao truckDao();

    public abstract DriverDao driverDao();

    public abstract TrailerDao trailerDao();

    public abstract LoadDao loadDao();

    public abstract CustomerDao customerDao();

    public abstract InvoiceDao invoiceDao();

    public abstract ExpenseDao expenseDao();

    public abstract MaintenanceDao maintenanceDao();

    public abstract HosLogDao hosLogDao();

    /**
     * Get singleton instance of database
     */
    public static TruckProDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (TruckProDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            TruckProDatabase.class,
                            DATABASE_NAME)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instance;
    }
}
