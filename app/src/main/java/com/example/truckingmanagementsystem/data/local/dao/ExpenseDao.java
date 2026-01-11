package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Expense;

import java.util.List;

/**
 * Data Access Object for Expense entity
 */
@Dao
public interface ExpenseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Expense expense);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Expense> expenses);

    @Update
    void update(Expense expense);

    @Delete
    void delete(Expense expense);

    @Query("DELETE FROM expenses WHERE id = :expenseId")
    void deleteById(String expenseId);

    @Query("DELETE FROM expenses")
    void deleteAll();

    @Query("SELECT * FROM expenses WHERE id = :expenseId")
    LiveData<Expense> getExpenseById(String expenseId);

    @Query("SELECT * FROM expenses ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getAllExpenses();

    @Query("SELECT * FROM expenses WHERE category = :category ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getExpensesByCategory(String category);

    @Query("SELECT * FROM expenses WHERE truckId = :truckId ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getExpensesByTruck(String truckId);

    @Query("SELECT * FROM expenses WHERE driverId = :driverId ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getExpensesByDriver(String driverId);

    @Query("SELECT * FROM expenses WHERE loadId = :loadId ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getExpensesByLoad(String loadId);

    @Query("SELECT * FROM expenses WHERE expenseDate >= :startDate AND expenseDate <= :endDate ORDER BY expenseDate DESC")
    LiveData<List<Expense>> getExpensesInRange(long startDate, long endDate);

    // Statistics
    @Query("SELECT SUM(amount) FROM expenses WHERE expenseDate >= :startDate AND expenseDate <= :endDate")
    double getTotalExpensesInRange(long startDate, long endDate);

    @Query("SELECT SUM(amount) FROM expenses WHERE category = :category AND expenseDate >= :startDate AND expenseDate <= :endDate")
    double getExpensesByCategoryInRange(String category, long startDate, long endDate);

    @Query("SELECT SUM(gallons) FROM expenses WHERE category = 'Fuel' AND expenseDate >= :startDate AND expenseDate <= :endDate")
    double getTotalFuelGallonsInRange(long startDate, long endDate);

    @Query("SELECT SUM(amount) FROM expenses WHERE driverId = :driverId AND reimbursable = 1 AND reimbursed = 0")
    double getUnreimbursedForDriver(String driverId);
}
