package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Customer;

import java.util.List;

/**
 * Data Access Object for Customer entity
 */
@Dao
public interface CustomerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Customer customer);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Customer> customers);

    @Update
    void update(Customer customer);

    @Delete
    void delete(Customer customer);

    @Query("DELETE FROM customers WHERE id = :customerId")
    void deleteById(String customerId);

    @Query("DELETE FROM customers")
    void deleteAll();

    @Query("SELECT * FROM customers WHERE id = :customerId")
    LiveData<Customer> getCustomerById(String customerId);

    @Query("SELECT * FROM customers WHERE id = :customerId")
    Customer getCustomerByIdSync(String customerId);

    @Query("SELECT * FROM customers WHERE isActive = 1 ORDER BY companyName ASC")
    LiveData<List<Customer>> getAllActiveCustomers();

    @Query("SELECT * FROM customers ORDER BY companyName ASC")
    LiveData<List<Customer>> getAllCustomers();

    @Query("SELECT * FROM customers WHERE type = :type AND isActive = 1 ORDER BY companyName ASC")
    LiveData<List<Customer>> getCustomersByType(String type);

    @Query("SELECT * FROM customers WHERE companyName LIKE '%' || :query || '%' AND isActive = 1 ORDER BY companyName ASC")
    LiveData<List<Customer>> searchCustomers(String query);

    @Query("UPDATE customers SET totalLoads = totalLoads + 1, totalRevenue = totalRevenue + :revenue WHERE id = :customerId")
    void updateStats(String customerId, double revenue);

    @Query("SELECT COUNT(*) FROM customers WHERE isActive = 1")
    int getActiveCustomerCount();
}
