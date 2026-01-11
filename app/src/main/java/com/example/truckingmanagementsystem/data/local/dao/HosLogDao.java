package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.HosLog;

import java.util.List;

/**
 * Data Access Object for HosLog entity
 */
@Dao
public interface HosLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(HosLog log);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<HosLog> logs);

    @Update
    void update(HosLog log);

    @Delete
    void delete(HosLog log);

    @Query("DELETE FROM hos_logs WHERE id = :logId")
    void deleteById(String logId);

    @Query("DELETE FROM hos_logs")
    void deleteAll();

    @Query("SELECT * FROM hos_logs WHERE id = :logId")
    LiveData<HosLog> getLogById(String logId);

    @Query("SELECT * FROM hos_logs ORDER BY logDate DESC, startTime DESC")
    LiveData<List<HosLog>> getAllLogs();

    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId ORDER BY logDate DESC, startTime DESC")
    LiveData<List<HosLog>> getLogsByDriver(String driverId);

    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId AND logDate = :date ORDER BY startTime ASC")
    LiveData<List<HosLog>> getLogsForDriverOnDate(String driverId, long date);

    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId AND logDate >= :startDate AND logDate <= :endDate ORDER BY logDate DESC, startTime ASC")
    LiveData<List<HosLog>> getLogsForDriverInRange(String driverId, long startDate, long endDate);

    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId AND certified = 0 ORDER BY logDate DESC")
    LiveData<List<HosLog>> getUncertifiedLogs(String driverId);

    @Query("SELECT * FROM hos_logs WHERE hasViolation = 1 ORDER BY logDate DESC")
    LiveData<List<HosLog>> getLogsWithViolations();

    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId AND hasViolation = 1 ORDER BY logDate DESC")
    LiveData<List<HosLog>> getViolationsForDriver(String driverId);

    // Get most recent status for driver
    @Query("SELECT * FROM hos_logs WHERE driverId = :driverId ORDER BY logDate DESC, endTime DESC LIMIT 1")
    HosLog getLatestLogForDriver(String driverId);

    // Certify logs
    @Query("UPDATE hos_logs SET certified = 1, certifiedAt = :timestamp WHERE driverId = :driverId AND logDate = :date")
    void certifyLogsForDate(String driverId, long date, long timestamp);

    // Statistics
    @Query("SELECT SUM(duration) FROM hos_logs WHERE driverId = :driverId AND dutyStatus = 'D' AND logDate >= :startDate AND logDate <= :endDate")
    double getDrivingHoursInRange(String driverId, long startDate, long endDate);

    @Query("SELECT COUNT(*) FROM hos_logs WHERE hasViolation = 1 AND logDate >= :startDate AND logDate <= :endDate")
    int getViolationCountInRange(long startDate, long endDate);
}
