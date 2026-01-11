package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Trailer;

import java.util.List;

/**
 * Data Access Object for Trailer entity
 */
@Dao
public interface TrailerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Trailer trailer);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Trailer> trailers);

    @Update
    void update(Trailer trailer);

    @Delete
    void delete(Trailer trailer);

    @Query("DELETE FROM trailers WHERE id = :trailerId")
    void deleteById(String trailerId);

    @Query("DELETE FROM trailers")
    void deleteAll();

    @Query("SELECT * FROM trailers WHERE id = :trailerId")
    LiveData<Trailer> getTrailerById(String trailerId);

    @Query("SELECT * FROM trailers WHERE id = :trailerId")
    Trailer getTrailerByIdSync(String trailerId);

    @Query("SELECT * FROM trailers WHERE isActive = 1 ORDER BY unitNumber ASC")
    LiveData<List<Trailer>> getAllActiveTrailers();

    @Query("SELECT * FROM trailers ORDER BY unitNumber ASC")
    LiveData<List<Trailer>> getAllTrailers();

    @Query("SELECT * FROM trailers WHERE status = :status AND isActive = 1")
    LiveData<List<Trailer>> getTrailersByStatus(String status);

    @Query("SELECT * FROM trailers WHERE status = 'Available' AND isActive = 1")
    LiveData<List<Trailer>> getAvailableTrailers();

    @Query("SELECT * FROM trailers WHERE type = :type AND status = 'Available' AND isActive = 1")
    LiveData<List<Trailer>> getAvailableTrailersByType(String type);

    @Query("UPDATE trailers SET status = :status, updatedAt = :timestamp WHERE id = :trailerId")
    void updateStatus(String trailerId, String status, long timestamp);

    @Query("SELECT COUNT(*) FROM trailers WHERE isActive = 1")
    int getActiveTrailerCount();

    @Query("SELECT COUNT(*) FROM trailers WHERE status = :status AND isActive = 1")
    int getTrailerCountByStatus(String status);
}
