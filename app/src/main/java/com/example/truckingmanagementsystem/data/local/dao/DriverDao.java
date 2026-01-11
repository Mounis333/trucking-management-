package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Driver;

import java.util.List;

/**
 * Data Access Object for Driver entity
 */
@Dao
public interface DriverDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Driver driver);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Driver> drivers);

    @Update
    void update(Driver driver);

    @Delete
    void delete(Driver driver);

    @Query("DELETE FROM drivers WHERE id = :driverId")
    void deleteById(String driverId);

    @Query("DELETE FROM drivers")
    void deleteAll();

    @Query("SELECT * FROM drivers WHERE id = :driverId")
    LiveData<Driver> getDriverById(String driverId);

    @Query("SELECT * FROM drivers WHERE id = :driverId")
    Driver getDriverByIdSync(String driverId);

    @Query("SELECT * FROM drivers WHERE userId = :userId LIMIT 1")
    Driver getDriverByUserId(String userId);

    @Query("SELECT * FROM drivers WHERE isActive = 1 ORDER BY lastName ASC")
    LiveData<List<Driver>> getAllActiveDrivers();

    @Query("SELECT * FROM drivers ORDER BY lastName ASC")
    LiveData<List<Driver>> getAllDrivers();

    @Query("SELECT * FROM drivers WHERE status = :status AND isActive = 1")
    LiveData<List<Driver>> getDriversByStatus(String status);

    @Query("SELECT * FROM drivers WHERE status = 'Available' AND isActive = 1")
    LiveData<List<Driver>> getAvailableDrivers();

    @Query("UPDATE drivers SET status = :status, updatedAt = :timestamp WHERE id = :driverId")
    void updateStatus(String driverId, String status, long timestamp);

    @Query("UPDATE drivers SET lastLatitude = :lat, lastLongitude = :lng, lastLocationUpdate = :timestamp WHERE id = :driverId")
    void updateLocation(String driverId, double lat, double lng, long timestamp);

    @Query("UPDATE drivers SET drivingHoursToday = :drivingHours, onDutyHoursToday = :onDutyHours, hoursAvailable = :hoursAvailable WHERE id = :driverId")
    void updateHos(String driverId, double drivingHours, double onDutyHours, double hoursAvailable);

    @Query("UPDATE drivers SET assignedTruckId = :truckId, updatedAt = :timestamp WHERE id = :driverId")
    void assignTruck(String driverId, String truckId, long timestamp);

    @Query("UPDATE drivers SET currentLoadId = :loadId, updatedAt = :timestamp WHERE id = :driverId")
    void assignLoad(String driverId, String loadId, long timestamp);

    @Query("SELECT COUNT(*) FROM drivers WHERE isActive = 1")
    int getActiveDriverCount();

    @Query("SELECT COUNT(*) FROM drivers WHERE status = :status AND isActive = 1")
    int getDriverCountByStatus(String status);

    // Compliance alerts
    @Query("SELECT * FROM drivers WHERE cdlExpiry < :threshold AND isActive = 1")
    LiveData<List<Driver>> getDriversWithExpiringCdl(long threshold);

    @Query("SELECT * FROM drivers WHERE medicalCardExpiry < :threshold AND isActive = 1")
    LiveData<List<Driver>> getDriversWithExpiringMedical(long threshold);

    @Query("SELECT * FROM drivers WHERE hoursAvailable < 2 AND isActive = 1")
    LiveData<List<Driver>> getDriversLowOnHours();
}
