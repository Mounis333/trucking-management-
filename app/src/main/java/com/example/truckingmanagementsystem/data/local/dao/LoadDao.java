package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Load;

import java.util.List;

/**
 * Data Access Object for Load entity
 */
@Dao
public interface LoadDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Load load);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Load> loads);

    @Update
    void update(Load load);

    @Delete
    void delete(Load load);

    @Query("DELETE FROM loads WHERE id = :loadId")
    void deleteById(String loadId);

    @Query("DELETE FROM loads")
    void deleteAll();

    @Query("SELECT * FROM loads WHERE id = :loadId")
    LiveData<Load> getLoadById(String loadId);

    @Query("SELECT * FROM loads WHERE id = :loadId")
    Load getLoadByIdSync(String loadId);

    @Query("SELECT * FROM loads WHERE loadNumber = :loadNumber LIMIT 1")
    Load getLoadByNumber(String loadNumber);

    @Query("SELECT * FROM loads WHERE isActive = 1 ORDER BY createdAt DESC")
    LiveData<List<Load>> getAllActiveLoads();

    @Query("SELECT * FROM loads ORDER BY createdAt DESC")
    LiveData<List<Load>> getAllLoads();

    @Query("SELECT * FROM loads WHERE status = :status AND isActive = 1 ORDER BY pickupDate ASC")
    LiveData<List<Load>> getLoadsByStatus(String status);

    @Query("SELECT * FROM loads WHERE status NOT IN ('Completed', 'Cancelled') AND isActive = 1 ORDER BY pickupDate ASC")
    LiveData<List<Load>> getActiveLoads();

    @Query("SELECT * FROM loads WHERE assignedDriverId = :driverId AND isActive = 1 ORDER BY pickupDate ASC")
    LiveData<List<Load>> getLoadsByDriver(String driverId);

    @Query("SELECT * FROM loads WHERE assignedDriverId = :driverId AND status NOT IN ('Completed', 'Cancelled') ORDER BY pickupDate ASC")
    LiveData<List<Load>> getActiveLoadsByDriver(String driverId);

    @Query("SELECT * FROM loads WHERE customerId = :customerId AND isActive = 1 ORDER BY createdAt DESC")
    LiveData<List<Load>> getLoadsByCustomer(String customerId);

    @Query("SELECT * FROM loads WHERE brokerId = :brokerId AND isActive = 1 ORDER BY createdAt DESC")
    LiveData<List<Load>> getLoadsByBroker(String brokerId);

    @Query("SELECT * FROM loads WHERE dispatcherId = :dispatcherId AND isActive = 1 ORDER BY createdAt DESC")
    LiveData<List<Load>> getLoadsByDispatcher(String dispatcherId);

    @Query("UPDATE loads SET status = :status, updatedAt = :timestamp WHERE id = :loadId")
    void updateStatus(String loadId, String status, long timestamp);

    @Query("UPDATE loads SET currentLatitude = :lat, currentLongitude = :lng, etaToDelivery = :eta WHERE id = :loadId")
    void updateTracking(String loadId, double lat, double lng, String eta);

    @Query("UPDATE loads SET actualPickupTime = :pickupTime, status = 'Picked Up', updatedAt = :timestamp WHERE id = :loadId")
    void markPickedUp(String loadId, long pickupTime, long timestamp);

    @Query("UPDATE loads SET actualDeliveryTime = :deliveryTime, status = 'Delivered', updatedAt = :timestamp WHERE id = :loadId")
    void markDelivered(String loadId, long deliveryTime, long timestamp);

    // Statistics
    @Query("SELECT COUNT(*) FROM loads WHERE isActive = 1")
    int getTotalLoadCount();

    @Query("SELECT COUNT(*) FROM loads WHERE status = :status AND isActive = 1")
    int getLoadCountByStatus(String status);

    @Query("SELECT SUM(totalRevenue) FROM loads WHERE status = 'Completed' AND createdAt >= :startDate AND createdAt <= :endDate")
    double getTotalRevenueInRange(long startDate, long endDate);

    @Query("SELECT SUM(totalMiles) FROM loads WHERE status = 'Completed' AND createdAt >= :startDate AND createdAt <= :endDate")
    double getTotalMilesInRange(long startDate, long endDate);

    @Query("SELECT * FROM loads WHERE pickupDate >= :startDate AND pickupDate <= :endDate AND isActive = 1 ORDER BY pickupDate ASC")
    LiveData<List<Load>> getLoadsInDateRange(long startDate, long endDate);

    // Search
    @Query("SELECT * FROM loads WHERE (loadNumber LIKE '%' || :query || '%' OR pickupCity LIKE '%' || :query || '%' OR deliveryCity LIKE '%' || :query || '%') AND isActive = 1 ORDER BY createdAt DESC")
    LiveData<List<Load>> searchLoads(String query);
}
