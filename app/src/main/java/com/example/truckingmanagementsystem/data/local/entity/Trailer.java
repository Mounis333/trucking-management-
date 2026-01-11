package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Trailer entity for trailer management
 */
@Entity(tableName = "trailers")
public class Trailer {

    @PrimaryKey
    @NonNull
    private String id;

    private String unitNumber;
    private String vin;
    private String type; // Dry Van, Reefer, Flatbed, Step Deck, Tanker, Lowboy
    private String make;
    private String model;
    private int year;
    private double length; // Feet
    private double maxWeight; // Max payload in lbs

    private String licensePlate;
    private String licenseState;

    private String status; // Available, In Use, Maintenance, Out of Service
    private String assignedTruckId;
    private String currentLoadId;

    // For Reefer trailers
    private boolean hasReefer;
    private String reeferMake;
    private String reeferModel;
    private double reeferTemperature;

    // Registration & Inspection
    private long registrationExpiry;
    private long inspectionExpiry;

    // Location
    private String currentLocation;
    private double lastLatitude;
    private double lastLongitude;

    private String notes;
    private boolean isActive;
    private long createdAt;
    private long updatedAt;

    // Default constructor
    public Trailer() {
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    public void setMaxWeight(double maxWeight) {
        this.maxWeight = maxWeight;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedTruckId() {
        return assignedTruckId;
    }

    public void setAssignedTruckId(String assignedTruckId) {
        this.assignedTruckId = assignedTruckId;
    }

    public String getCurrentLoadId() {
        return currentLoadId;
    }

    public void setCurrentLoadId(String currentLoadId) {
        this.currentLoadId = currentLoadId;
    }

    public boolean isHasReefer() {
        return hasReefer;
    }

    public void setHasReefer(boolean hasReefer) {
        this.hasReefer = hasReefer;
    }

    public String getReeferMake() {
        return reeferMake;
    }

    public void setReeferMake(String reeferMake) {
        this.reeferMake = reeferMake;
    }

    public String getReeferModel() {
        return reeferModel;
    }

    public void setReeferModel(String reeferModel) {
        this.reeferModel = reeferModel;
    }

    public double getReeferTemperature() {
        return reeferTemperature;
    }

    public void setReeferTemperature(double reeferTemperature) {
        this.reeferTemperature = reeferTemperature;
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

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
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

    // Helper methods
    public String getDisplayName() {
        return unitNumber + " - " + type + " (" + length + "ft)";
    }
}
