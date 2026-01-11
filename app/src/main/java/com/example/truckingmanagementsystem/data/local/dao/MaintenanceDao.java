package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.MaintenanceRecord;

import java.util.List;

/**
 * Data Access Object for MaintenanceRecord entity
 */
@Dao
public interface MaintenanceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(MaintenanceRecord record);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<MaintenanceRecord> records);

    @Update
    void update(MaintenanceRecord record);

    @Delete
    void delete(MaintenanceRecord record);

    @Query("DELETE FROM maintenance_records WHERE id = :recordId")
    void deleteById(String recordId);

    @Query("DELETE FROM maintenance_records")
    void deleteAll();

    @Query("SELECT * FROM maintenance_records WHERE id = :recordId")
    LiveData<MaintenanceRecord> getRecordById(String recordId);

    @Query("SELECT * FROM maintenance_records ORDER BY serviceDate DESC")
    LiveData<List<MaintenanceRecord>> getAllRecords();

    @Query("SELECT * FROM maintenance_records WHERE truckId = :truckId ORDER BY serviceDate DESC")
    LiveData<List<MaintenanceRecord>> getRecordsByTruck(String truckId);

    @Query("SELECT * FROM maintenance_records WHERE trailerId = :trailerId ORDER BY serviceDate DESC")
    LiveData<List<MaintenanceRecord>> getRecordsByTrailer(String trailerId);

    @Query("SELECT * FROM maintenance_records WHERE status = :status ORDER BY serviceDate DESC")
    LiveData<List<MaintenanceRecord>> getRecordsByStatus(String status);

    @Query("SELECT * FROM maintenance_records WHERE status = 'Scheduled' ORDER BY nextServiceDate ASC")
    LiveData<List<MaintenanceRecord>> getScheduledMaintenance();

    @Query("SELECT * FROM maintenance_records WHERE nextServiceDate < :threshold")
    LiveData<List<MaintenanceRecord>> getUpcomingMaintenance(long threshold);

    // Statistics
    @Query("SELECT SUM(cost) FROM maintenance_records WHERE truckId = :truckId")
    double getTotalCostByTruck(String truckId);

    @Query("SELECT SUM(cost) FROM maintenance_records WHERE serviceDate >= :startDate AND serviceDate <= :endDate")
    double getTotalCostInRange(long startDate, long endDate);
}
