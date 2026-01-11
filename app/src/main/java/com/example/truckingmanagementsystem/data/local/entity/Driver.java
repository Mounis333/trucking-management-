package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Driver entity with CDL and compliance tracking
 */
@Entity(tableName = "drivers")
public class Driver {

    @PrimaryKey
    @NonNull
    private String id;

    private String userId; // Link to User account
    private String employeeId; // Company employee ID
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String profileImage;

    // CDL Information
    private String cdlNumber;
    private String cdlState;
    private String cdlClass; // A, B, C
    private String cdlEndorsements; // H (Hazmat), N (Tanker), P (Passenger), T (Double/Triple)
    private long cdlExpiry;

    // Medical Certificate
    private String medicalCardNumber;
    private long medicalCardExpiry;

    // Employment
    private long hireDate;
    private double payRatePerMile;
    private double payRatePercentage; // Percentage of load rate
    private String payType; // Per Mile, Percentage, Hourly

    // Current Status
    private String status; // Available, On Duty, Driving, Off Duty, Sleeper
    private String assignedTruckId;
    private String currentLoadId;

    // HOS Tracking
    private double drivingHoursToday;
    private double onDutyHoursToday;
    private double hoursAvailable; // Remaining drive time
    private long cycleStartDate; // 70-hour cycle start

    // Location
    private double lastLatitude;
    private double lastLongitude;
    private long lastLocationUpdate;

    // Compliance
    private long lastDrugTest;
    private long lastMvrCheck;
    private boolean hazmatEndorsement;
    private boolean twicCard;
    private long twicExpiry;

    private String emergencyContactName;
    private String emergencyContactPhone;

    private String notes;
    private boolean isActive;
    private long createdAt;
    private long updatedAt;

    // Default constructor
    public Driver() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public String getCdlNumber() {
        return cdlNumber;
    }

    public void setCdlNumber(String cdlNumber) {
        this.cdlNumber = cdlNumber;
    }

    public String getCdlState() {
        return cdlState;
    }

    public void setCdlState(String cdlState) {
        this.cdlState = cdlState;
    }

    public String getCdlClass() {
        return cdlClass;
    }

    public void setCdlClass(String cdlClass) {
        this.cdlClass = cdlClass;
    }

    public String getCdlEndorsements() {
        return cdlEndorsements;
    }

    public void setCdlEndorsements(String cdlEndorsements) {
        this.cdlEndorsements = cdlEndorsements;
    }

    public long getCdlExpiry() {
        return cdlExpiry;
    }

    public void setCdlExpiry(long cdlExpiry) {
        this.cdlExpiry = cdlExpiry;
    }

    public String getMedicalCardNumber() {
        return medicalCardNumber;
    }

    public void setMedicalCardNumber(String medicalCardNumber) {
        this.medicalCardNumber = medicalCardNumber;
    }

    public long getMedicalCardExpiry() {
        return medicalCardExpiry;
    }

    public void setMedicalCardExpiry(long medicalCardExpiry) {
        this.medicalCardExpiry = medicalCardExpiry;
    }

    public long getHireDate() {
        return hireDate;
    }

    public void setHireDate(long hireDate) {
        this.hireDate = hireDate;
    }

    public double getPayRatePerMile() {
        return payRatePerMile;
    }

    public void setPayRatePerMile(double payRatePerMile) {
        this.payRatePerMile = payRatePerMile;
    }

    public double getPayRatePercentage() {
        return payRatePercentage;
    }

    public void setPayRatePercentage(double payRatePercentage) {
        this.payRatePercentage = payRatePercentage;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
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

    public double getDrivingHoursToday() {
        return drivingHoursToday;
    }

    public void setDrivingHoursToday(double drivingHoursToday) {
        this.drivingHoursToday = drivingHoursToday;
    }

    public double getOnDutyHoursToday() {
        return onDutyHoursToday;
    }

    public void setOnDutyHoursToday(double onDutyHoursToday) {
        this.onDutyHoursToday = onDutyHoursToday;
    }

    public double getHoursAvailable() {
        return hoursAvailable;
    }

    public void setHoursAvailable(double hoursAvailable) {
        this.hoursAvailable = hoursAvailable;
    }

    public long getCycleStartDate() {
        return cycleStartDate;
    }

    public void setCycleStartDate(long cycleStartDate) {
        this.cycleStartDate = cycleStartDate;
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

    public long getLastDrugTest() {
        return lastDrugTest;
    }

    public void setLastDrugTest(long lastDrugTest) {
        this.lastDrugTest = lastDrugTest;
    }

    public long getLastMvrCheck() {
        return lastMvrCheck;
    }

    public void setLastMvrCheck(long lastMvrCheck) {
        this.lastMvrCheck = lastMvrCheck;
    }

    public boolean isHazmatEndorsement() {
        return hazmatEndorsement;
    }

    public void setHazmatEndorsement(boolean hazmatEndorsement) {
        this.hazmatEndorsement = hazmatEndorsement;
    }

    public boolean isTwicCard() {
        return twicCard;
    }

    public void setTwicCard(boolean twicCard) {
        this.twicCard = twicCard;
    }

    public long getTwicExpiry() {
        return twicExpiry;
    }

    public void setTwicExpiry(long twicExpiry) {
        this.twicExpiry = twicExpiry;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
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
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFullAddress() {
        return address + ", " + city + ", " + state + " " + zipCode;
    }
}
