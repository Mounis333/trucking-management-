package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Invoice entity for billing and payments
 */
@Entity(tableName = "invoices")
public class Invoice {

    @PrimaryKey
    @NonNull
    private String id;

    private String invoiceNumber;
    private String loadId;
    private String loadNumber;
    private String customerId;
    private String customerName;
    private String brokerId;
    private String brokerName;

    // Invoice Details
    private long invoiceDate;
    private long dueDate;
    private String status; // Draft, Sent, Paid, Overdue, Cancelled

    // Line Items
    private double lineHaul; // Base rate
    private double fuelSurcharge;
    private double detention;
    private double lumper;
    private double accessorials;
    private double adjustments;
    private String adjustmentNotes;

    // Totals
    private double subtotal;
    private double taxRate;
    private double taxAmount;
    private double totalAmount;

    // Payment
    private double amountPaid;
    private double balanceDue;
    private long paymentDate;
    private String paymentMethod;
    private String checkNumber;
    private String transactionId;

    // Reference
    private String bolNumber;
    private String proNumber;
    private String referenceNumber;

    // PDF
    private String pdfUrl;

    private String notes;
    private long createdAt;
    private long updatedAt;

    // Default constructor
    public Invoice() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getLoadId() {
        return loadId;
    }

    public void setLoadId(String loadId) {
        this.loadId = loadId;
    }

    public String getLoadNumber() {
        return loadNumber;
    }

    public void setLoadNumber(String loadNumber) {
        this.loadNumber = loadNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBrokerId() {
        return brokerId;
    }

    public void setBrokerId(String brokerId) {
        this.brokerId = brokerId;
    }

    public String getBrokerName() {
        return brokerName;
    }

    public void setBrokerName(String brokerName) {
        this.brokerName = brokerName;
    }

    public long getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(long invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public long getDueDate() {
        return dueDate;
    }

    public void setDueDate(long dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getLineHaul() {
        return lineHaul;
    }

    public void setLineHaul(double lineHaul) {
        this.lineHaul = lineHaul;
    }

    public double getFuelSurcharge() {
        return fuelSurcharge;
    }

    public void setFuelSurcharge(double fuelSurcharge) {
        this.fuelSurcharge = fuelSurcharge;
    }

    public double getDetention() {
        return detention;
    }

    public void setDetention(double detention) {
        this.detention = detention;
    }

    public double getLumper() {
        return lumper;
    }

    public void setLumper(double lumper) {
        this.lumper = lumper;
    }

    public double getAccessorials() {
        return accessorials;
    }

    public void setAccessorials(double accessorials) {
        this.accessorials = accessorials;
    }

    public double getAdjustments() {
        return adjustments;
    }

    public void setAdjustments(double adjustments) {
        this.adjustments = adjustments;
    }

    public String getAdjustmentNotes() {
        return adjustmentNotes;
    }

    public void setAdjustmentNotes(String adjustmentNotes) {
        this.adjustmentNotes = adjustmentNotes;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public double getBalanceDue() {
        return balanceDue;
    }

    public void setBalanceDue(double balanceDue) {
        this.balanceDue = balanceDue;
    }

    public long getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(long paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(String checkNumber) {
        this.checkNumber = checkNumber;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getBolNumber() {
        return bolNumber;
    }

    public void setBolNumber(String bolNumber) {
        this.bolNumber = bolNumber;
    }

    public String getProNumber() {
        return proNumber;
    }

    public void setProNumber(String proNumber) {
        this.proNumber = proNumber;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Helper methods
    public void calculateTotals() {
        subtotal = lineHaul + fuelSurcharge + detention + lumper + accessorials + adjustments;
        taxAmount = subtotal * (taxRate / 100);
        totalAmount = subtotal + taxAmount;
        balanceDue = totalAmount - amountPaid;
    }

    public boolean isOverdue() {
        return "Sent".equals(status) && System.currentTimeMillis() > dueDate;
    }
}
