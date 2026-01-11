package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Maintenance record for vehicle service tracking
 */
@Entity(tableName = "maintenance_records")
public class MaintenanceRecord {

    @PrimaryKey
    @NonNull
    private String id;

    private String truckId;
    private String trailerId;
    private String unitNumber;

    private String type; // Oil Change, Tires, Brakes, Engine, Transmission, etc.
    private String description;
    private double cost;
    private double laborCost;
    private double partsCost;

    private String vendor;
    private String vendorContact;
    private String vendorPhone;

    private long serviceDate;
    private double odometerAtService;
    private double nextServiceOdometer;
    private long nextServiceDate;

    private String status; // Scheduled, In Progress, Completed
    private String workOrderNumber;
    private String invoiceNumber;

    private String notes;
    private String receipts; // Comma-separated URLs
    private String createdBy;
    private long createdAt;
    private long updatedAt;

    // Default constructor
    public MaintenanceRecord() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    public String getTrailerId() {
        return trailerId;
    }

    public void setTrailerId(String trailerId) {
        this.trailerId = trailerId;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getLaborCost() {
        return laborCost;
    }

    public void setLaborCost(double laborCost) {
        this.laborCost = laborCost;
    }

    public double getPartsCost() {
        return partsCost;
    }

    public void setPartsCost(double partsCost) {
        this.partsCost = partsCost;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getVendorContact() {
        return vendorContact;
    }

    public void setVendorContact(String vendorContact) {
        this.vendorContact = vendorContact;
    }

    public String getVendorPhone() {
        return vendorPhone;
    }

    public void setVendorPhone(String vendorPhone) {
        this.vendorPhone = vendorPhone;
    }

    public long getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(long serviceDate) {
        this.serviceDate = serviceDate;
    }

    public double getOdometerAtService() {
        return odometerAtService;
    }

    public void setOdometerAtService(double odometerAtService) {
        this.odometerAtService = odometerAtService;
    }

    public double getNextServiceOdometer() {
        return nextServiceOdometer;
    }

    public void setNextServiceOdometer(double nextServiceOdometer) {
        this.nextServiceOdometer = nextServiceOdometer;
    }

    public long getNextServiceDate() {
        return nextServiceDate;
    }

    public void setNextServiceDate(long nextServiceDate) {
        this.nextServiceDate = nextServiceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getReceipts() {
        return receipts;
    }

    public void setReceipts(String receipts) {
        this.receipts = receipts;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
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

    // Helper method
    public double getTotalCost() {
        return laborCost + partsCost;
    }
}
