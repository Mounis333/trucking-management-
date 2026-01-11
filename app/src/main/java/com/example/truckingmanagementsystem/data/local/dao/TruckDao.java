package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Truck;

import java.util.List;

/**
 * Data Access Object for Truck entity
 */
@Dao
public interface TruckDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Truck truck);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Truck> trucks);

    @Update
    void update(Truck truck);

    @Delete
    void delete(Truck truck);

    @Query("DELETE FROM trucks WHERE id = :truckId")
    void deleteById(String truckId);

    @Query("DELETE FROM trucks")
    void deleteAll();

    @Query("SELECT * FROM trucks WHERE id = :truckId")
    LiveData<Truck> getTruckById(String truckId);

    @Query("SELECT * FROM trucks WHERE id = :truckId")
    Truck getTruckByIdSync(String truckId);

    @Query("SELECT * FROM trucks WHERE unitNumber = :unitNumber LIMIT 1")
    Truck getTruckByUnitNumber(String unitNumber);

    @Query("SELECT * FROM trucks WHERE isActive = 1 ORDER BY unitNumber ASC")
    LiveData<List<Truck>> getAllActiveTrucks();

    @Query("SELECT * FROM trucks ORDER BY unitNumber ASC")
    LiveData<List<Truck>> getAllTrucks();

    @Query("SELECT * FROM trucks WHERE status = :status AND isActive = 1")
    LiveData<List<Truck>> getTrucksByStatus(String status);

    @Query("SELECT * FROM trucks WHERE status = 'Available' AND isActive = 1")
    LiveData<List<Truck>> getAvailableTrucks();

    @Query("SELECT * FROM trucks WHERE assignedDriverId = :driverId LIMIT 1")
    Truck getTruckByDriver(String driverId);

    @Query("UPDATE trucks SET status = :status, updatedAt = :timestamp WHERE id = :truckId")
    void updateStatus(String truckId, String status, long timestamp);

    @Query("UPDATE trucks SET lastLatitude = :lat, lastLongitude = :lng, lastLocationUpdate = :timestamp WHERE id = :truckId")
    void updateLocation(String truckId, double lat, double lng, long timestamp);

    @Query("UPDATE trucks SET assignedDriverId = :driverId, updatedAt = :timestamp WHERE id = :truckId")
    void assignDriver(String truckId, String driverId, long timestamp);

    @Query("SELECT COUNT(*) FROM trucks WHERE isActive = 1")
    int getActiveTruckCount();

    @Query("SELECT COUNT(*) FROM trucks WHERE status = :status AND isActive = 1")
    int getTruckCountByStatus(String status);

    // For expiry alerts
    @Query("SELECT * FROM trucks WHERE insuranceExpiry < :threshold AND isActive = 1")
    LiveData<List<Truck>> getTrucksWithExpiringInsurance(long threshold);

    @Query("SELECT * FROM trucks WHERE registrationExpiry < :threshold AND isActive = 1")
    LiveData<List<Truck>> getTrucksWithExpiringRegistration(long threshold);

    @Query("SELECT * FROM trucks WHERE inspectionExpiry < :threshold AND isActive = 1")
    LiveData<List<Truck>> getTrucksWithExpiringInspection(long threshold);
}
