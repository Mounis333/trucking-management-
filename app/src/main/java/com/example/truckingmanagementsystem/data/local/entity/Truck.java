package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Truck/Vehicle entity for fleet management
 */
@Entity(tableName = "trucks")
public class Truck {

    @PrimaryKey
    @NonNull
    private String id;

    private String unitNumber;
    private String vin;
    private String make;
    private String model;
    private int year;
    private String licensePlate;
    private String licenseState;

    private String fuelType;
    private double fuelCapacity;
    private double currentMileage;

    private String status;
    private String assignedDriverId;
    private String currentTrailerId;

    // Insurance & Registration
    private String insurancePolicy;
    private long insuranceExpiry;
    private long registrationExpiry;
    private long inspectionExpiry;

    // ELD/GPS Info
    private String eldDeviceId;
    private double lastLatitude;
    private double lastLongitude;
    private double currentSpeed;
    private long lastLocationUpdate;

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    private String notes;
    private boolean isActive;
    private long createdAt;
    private long updatedAt;

    // Maintenance Tracking (Predictive)
    private double lastServiceMileage;
    private long lastServiceDate;
    private double nextServiceDueMileage;

    public Truck() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getLicenseState() {
        return licenseState;
    }

    public void setLicenseState(String licenseState) {
        this.licenseState = licenseState;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public double getFuelCapacity() {
        return fuelCapacity;
    }

    public void setFuelCapacity(double fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public double getCurrentMileage() {
        return currentMileage;
    }

    public void setCurrentMileage(double currentMileage) {
        this.currentMileage = currentMileage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedDriverId() {
        return assignedDriverId;
    }

    public void setAssignedDriverId(String assignedDriverId) {
        this.assignedDriverId = assignedDriverId;
    }

    public String getCurrentTrailerId() {
        return currentTrailerId;
    }

    public void setCurrentTrailerId(String currentTrailerId) {
        this.currentTrailerId = currentTrailerId;
    }

    public String getInsurancePolicy() {
        return insurancePolicy;
    }

    public void setInsurancePolicy(String insurancePolicy) {
        this.insurancePolicy = insurancePolicy;
    }

    public long getInsuranceExpiry() {
        return insuranceExpiry;
    }

    public void setInsuranceExpiry(long insuranceExpiry) {
        this.insuranceExpiry = insuranceExpiry;
    }

    public long getRegistrationExpiry() {
        return registrationExpiry;
    }

    public void setRegistrationExpiry(long registrationExpiry) {
        this.registrationExpiry = registrationExpiry;
    }

    public long getInspectionExpiry() {
        return inspectionExpiry;
    }

    public void setInspectionExpiry(long inspectionExpiry) {
        this.inspectionExpiry = inspectionExpiry;
    }

    public String getEldDeviceId() {
        return eldDeviceId;
    }

    public void setEldDeviceId(String eldDeviceId) {
        this.eldDeviceId = eldDeviceId;
    }

    public double getLastLatitude() {
        return lastLatitude;
    }

    public void setLastLatitude(double lastLatitude) {
        this.lastLatitude = lastLatitude;
    }

    public double getLastLongitude() {
        return lastLongitude;
    }

    public void setLastLongitude(double lastLongitude) {
        this.lastLongitude = lastLongitude;
    }

    public long getLastLocationUpdate() {
        return lastLocationUpdate;
    }

    public void setLastLocationUpdate(long lastLocationUpdate) {
        this.lastLocationUpdate = lastLocationUpdate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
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

    // Maintenance Tracking Getters/Setters
    public double getLastServiceMileage() {
        return lastServiceMileage;
    }

    public void setLastServiceMileage(double lastServiceMileage) {
        this.lastServiceMileage = lastServiceMileage;
    }

    public long getLastServiceDate() {
        return lastServiceDate;
    }

    public void setLastServiceDate(long lastServiceDate) {
        this.lastServiceDate = lastServiceDate;
    }

    public double getNextServiceDueMileage() {
        return nextServiceDueMileage;
    }

    public void setNextServiceDueMileage(double nextServiceDueMileage) {
        this.nextServiceDueMileage = nextServiceDueMileage;
    }

    /**
     * Checks if maintenance is required based on mileage.
     * Service Interval: 15,000 miles (Standard for Heavy Duty Trucks)
     */
    public boolean isMaintenanceDue() {
        return currentMileage >= nextServiceDueMileage;
    }

    public int getMaintenanceUrgencyLevel() {
        double milesRemaining = nextServiceDueMileage - currentMileage;
        if (milesRemaining < 0)
            return 2; // Critical (Overdue)
        if (milesRemaining < 1000)
            return 1; // Warning (Due soon)
        return 0; // OK
    }

    public String getDisplayName() {
        return unitNumber + " - " + year + " " + make + " " + model;
    }
}
