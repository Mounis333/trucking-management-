package com.example.truckingmanagementsystem.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.example.truckingmanagementsystem.data.local.entity.Invoice;

import java.util.List;

/**
 * Data Access Object for Invoice entity
 */
@Dao
public interface InvoiceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Invoice invoice);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Invoice> invoices);

    @Update
    void update(Invoice invoice);

    @Delete
    void delete(Invoice invoice);

    @Query("DELETE FROM invoices WHERE id = :invoiceId")
    void deleteById(String invoiceId);

    @Query("DELETE FROM invoices")
    void deleteAll();

    @Query("SELECT * FROM invoices WHERE id = :invoiceId")
    LiveData<Invoice> getInvoiceById(String invoiceId);

    @Query("SELECT * FROM invoices WHERE id = :invoiceId")
    Invoice getInvoiceByIdSync(String invoiceId);

    @Query("SELECT * FROM invoices ORDER BY invoiceDate DESC")
    LiveData<List<Invoice>> getAllInvoices();

    @Query("SELECT * FROM invoices WHERE status = :status ORDER BY invoiceDate DESC")
    LiveData<List<Invoice>> getInvoicesByStatus(String status);

    @Query("SELECT * FROM invoices WHERE customerId = :customerId ORDER BY invoiceDate DESC")
    LiveData<List<Invoice>> getInvoicesByCustomer(String customerId);

    @Query("SELECT * FROM invoices WHERE loadId = :loadId LIMIT 1")
    Invoice getInvoiceByLoad(String loadId);

    @Query("UPDATE invoices SET status = :status, updatedAt = :timestamp WHERE id = :invoiceId")
    void updateStatus(String invoiceId, String status, long timestamp);

    @Query("UPDATE invoices SET amountPaid = amountPaid + :payment, balanceDue = balanceDue - :payment, paymentDate = :paymentDate, paymentMethod = :method, status = CASE WHEN balanceDue - :payment <= 0 THEN 'Paid' ELSE status END WHERE id = :invoiceId")
    void recordPayment(String invoiceId, double payment, long paymentDate, String method);

    // Statistics
    @Query("SELECT SUM(totalAmount) FROM invoices WHERE status = 'Paid' AND invoiceDate >= :startDate AND invoiceDate <= :endDate")
    double getPaidAmountInRange(long startDate, long endDate);

    @Query("SELECT SUM(balanceDue) FROM invoices WHERE status IN ('Sent', 'Overdue')")
    double getTotalOutstanding();

    @Query("SELECT SUM(balanceDue) FROM invoices WHERE status = 'Overdue'")
    double getTotalOverdue();

    @Query("SELECT COUNT(*) FROM invoices WHERE status = :status")
    int getInvoiceCountByStatus(String status);

    @Query("SELECT * FROM invoices WHERE dueDate < :today AND status = 'Sent'")
    LiveData<List<Invoice>> getOverdueInvoices(long today);
}
