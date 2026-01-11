package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * HOS Log entity for Hours of Service compliance tracking per FMCSA regulations
 */
@Entity(tableName = "hos_logs")
public class HosLog {

    @PrimaryKey
    @NonNull
    private String id;

    private String driverId;
    private String driverName;
    private String truckId;
    private String truckUnit;

    private long logDate; // Date of log
    private String dutyStatus; // OFF, SB (Sleeper), D (Driving), ON (On Duty)

    private long startTime;
    private long endTime;
    private double duration; // Hours

    private String location;
    private double latitude;
    private double longitude;

    // Running totals at end of this segment
    private double drivingHoursToday;
    private double onDutyHoursToday;
    private double offDutyHoursToday;
    private double sleeperHoursToday;

    // 70-hour/8-day cycle
    private double cycleHoursUsed;
    private double cycleHoursRemaining;

    // Violations
    private boolean hasViolation;
    private String violationType;
    private String violationDescription;

    private String remarks;
    private boolean certified; // Driver certified the log
    private long certifiedAt;
    private boolean edited; // Was this log edited?
    private String editReason;

    private String eldRecordId; // ELD record reference
    private String eldRecordStatus; // Active, Inactive-Changed, Inactive-Deleted
    private String eldRecordOrigin; // Auto, Edited, Driver, ELD

    private long createdAt;
    private long updatedAt;

    // Default constructor
    public HosLog() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
    }

    public String getTruckUnit() {
        return truckUnit;
    }

    public void setTruckUnit(String truckUnit) {
        this.truckUnit = truckUnit;
    }

    public long getLogDate() {
        return logDate;
    }

    public void setLogDate(long logDate) {
        this.logDate = logDate;
    }

    public String getDutyStatus() {
        return dutyStatus;
    }

    public void setDutyStatus(String dutyStatus) {
        this.dutyStatus = dutyStatus;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public long getDurationMinutes() {
        return (long) (duration * 60);
    }

    public void setDurationMinutes(long minutes) {
        this.duration = minutes / 60.0;
    }

    public String getStatus() {
        return dutyStatus;
    }

    public void setStatus(String status) {
        this.dutyStatus = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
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

    public double getOffDutyHoursToday() {
        return offDutyHoursToday;
    }

    public void setOffDutyHoursToday(double offDutyHoursToday) {
        this.offDutyHoursToday = offDutyHoursToday;
    }

    public double getSleeperHoursToday() {
        return sleeperHoursToday;
    }

    public void setSleeperHoursToday(double sleeperHoursToday) {
        this.sleeperHoursToday = sleeperHoursToday;
    }

    public double getCycleHoursUsed() {
        return cycleHoursUsed;
    }

    public void setCycleHoursUsed(double cycleHoursUsed) {
        this.cycleHoursUsed = cycleHoursUsed;
    }

    public double getCycleHoursRemaining() {
        return cycleHoursRemaining;
    }

    public void setCycleHoursRemaining(double cycleHoursRemaining) {
        this.cycleHoursRemaining = cycleHoursRemaining;
    }

    public boolean isHasViolation() {
        return hasViolation;
    }

    public void setHasViolation(boolean hasViolation) {
        this.hasViolation = hasViolation;
    }

    public String getViolationType() {
        return violationType;
    }

    public void setViolationType(String violationType) {
        this.violationType = violationType;
    }

    public String getViolationDescription() {
        return violationDescription;
    }

    public void setViolationDescription(String violationDescription) {
        this.violationDescription = violationDescription;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public boolean isCertified() {
        return certified;
    }

    public void setCertified(boolean certified) {
        this.certified = certified;
    }

    public long getCertifiedAt() {
        return certifiedAt;
    }

    public void setCertifiedAt(long certifiedAt) {
        this.certifiedAt = certifiedAt;
    }

    public boolean isEdited() {
        return edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }

    public String getEditReason() {
        return editReason;
    }

    public void setEditReason(String editReason) {
        this.editReason = editReason;
    }

    public String getEldRecordId() {
        return eldRecordId;
    }

    public void setEldRecordId(String eldRecordId) {
        this.eldRecordId = eldRecordId;
    }

    public String getEldRecordStatus() {
        return eldRecordStatus;
    }

    public void setEldRecordStatus(String eldRecordStatus) {
        this.eldRecordStatus = eldRecordStatus;
    }

    public String getEldRecordOrigin() {
        return eldRecordOrigin;
    }

    public void setEldRecordOrigin(String eldRecordOrigin) {
        this.eldRecordOrigin = eldRecordOrigin;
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
    public String getDutyStatusDisplay() {
        switch (dutyStatus) {
            case "OFF":
                return "Off Duty";
            case "SB":
                return "Sleeper Berth";
            case "D":
                return "Driving";
            case "ON":
                return "On Duty (Not Driving)";
            default:
                return dutyStatus;
        }
    }

    public double getDriveTimeRemaining() {
        return 11.0 - drivingHoursToday; // 11-hour driving limit
    }
}
