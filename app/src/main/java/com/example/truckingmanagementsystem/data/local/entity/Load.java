package com.example.truckingmanagementsystem.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Load entity for shipment/freight management
 */
@Entity(tableName = "loads")
public class Load {

    @PrimaryKey
    @NonNull
    private String id;

    private String loadNumber; // System-generated or custom
    private String referenceNumber; // Customer reference

    // Customer/Broker Info
    private String customerId;
    private String brokerId;
    private String customerName;
    private String brokerName;

    // Assignment
    private String assignedDriverId;
    private String assignedTruckId;
    private String assignedTrailerId;
    private String dispatcherId;

    // Origin (Pickup)
    private String pickupCompany;
    private String pickupAddress;
    private String pickupCity;
    private String pickupState;
    private String pickupZip;
    private double pickupLatitude;
    private double pickupLongitude;
    private long pickupDate;
    private String pickupTimeWindow; // e.g., "8:00 AM - 12:00 PM"
    private String pickupContact;
    private String pickupPhone;
    private String pickupNotes;

    // Destination (Delivery)
    private String deliveryCompany;
    private String deliveryAddress;
    private String deliveryCity;
    private String deliveryState;
    private String deliveryZip;
    private double deliveryLatitude;
    private double deliveryLongitude;
    private long deliveryDate;
    private String deliveryTimeWindow;
    private String deliveryContact;
    private String deliveryPhone;
    private String deliveryNotes;

    // Load Details
    private String commodity; // Type of freight
    private double weight; // lbs
    private int pieces; // Number of items
    private String dimensions; // e.g., "48x40x48"
    private String trailerType; // Required trailer type
    private boolean hazmat;
    private String hazmatClass;
    private double temperature; // For reefer loads

    // Mileage & Distance
    private double totalMiles;
    private double deadheadMiles; // Empty miles to pickup
    private double loadedMiles;

    // Financials
    private double rate; // Total rate
    private double ratePerMile;
    private double fuelSurcharge;
    private double detention; // Detention charges
    private double lumper; // Lumper fees
    private double accessorials; // Additional charges
    private double totalRevenue;

    // Status & Tracking
    private String status; // Created, Assigned, Picked Up, In Transit, Delivered, Completed
    private long actualPickupTime;
    private long actualDeliveryTime;
    private double currentLatitude;
    private double currentLongitude;
    private String etaToDelivery;

    // Documents
    private String bolNumber;
    private String podNumber;
    private String rateConUrl;
    private String bolUrl;
    private String podUrl;

    private String notes;
    private boolean isActive;
    private long createdAt;
    private long updatedAt;

    // Default constructor
    public Load() {
    }

    // Getters and Setters
    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public String getLoadNumber() {
        return loadNumber;
    }

    public void setLoadNumber(String loadNumber) {
        this.loadNumber = loadNumber;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBrokerId() {
        return brokerId;
    }

    public void setBrokerId(String brokerId) {
        this.brokerId = brokerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBrokerName() {
        return brokerName;
    }

    public void setBrokerName(String brokerName) {
        this.brokerName = brokerName;
    }

    public String getAssignedDriverId() {
        return assignedDriverId;
    }

    public void setAssignedDriverId(String assignedDriverId) {
        this.assignedDriverId = assignedDriverId;
    }

    public String getAssignedTruckId() {
        return assignedTruckId;
    }

    public void setAssignedTruckId(String assignedTruckId) {
        this.assignedTruckId = assignedTruckId;
    }

    public String getAssignedTrailerId() {
        return assignedTrailerId;
    }

    public void setAssignedTrailerId(String assignedTrailerId) {
        this.assignedTrailerId = assignedTrailerId;
    }

    public String getDispatcherId() {
        return dispatcherId;
    }

    public void setDispatcherId(String dispatcherId) {
        this.dispatcherId = dispatcherId;
    }

    public String getPickupCompany() {
        return pickupCompany;
    }

    public void setPickupCompany(String pickupCompany) {
        this.pickupCompany = pickupCompany;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public String getPickupCity() {
        return pickupCity;
    }

    public void setPickupCity(String pickupCity) {
        this.pickupCity = pickupCity;
    }

    public String getPickupState() {
        return pickupState;
    }

    public void setPickupState(String pickupState) {
        this.pickupState = pickupState;
    }

    public String getPickupZip() {
        return pickupZip;
    }

    public void setPickupZip(String pickupZip) {
        this.pickupZip = pickupZip;
    }

    public double getPickupLatitude() {
        return pickupLatitude;
    }

    public void setPickupLatitude(double pickupLatitude) {
        this.pickupLatitude = pickupLatitude;
    }

    public double getPickupLongitude() {
        return pickupLongitude;
    }

    public void setPickupLongitude(double pickupLongitude) {
        this.pickupLongitude = pickupLongitude;
    }

    public long getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(long pickupDate) {
        this.pickupDate = pickupDate;
    }

    public String getPickupTimeWindow() {
        return pickupTimeWindow;
    }

    public void setPickupTimeWindow(String pickupTimeWindow) {
        this.pickupTimeWindow = pickupTimeWindow;
    }

    public String getPickupContact() {
        return pickupContact;
    }

    public void setPickupContact(String pickupContact) {
        this.pickupContact = pickupContact;
    }

    public String getPickupPhone() {
        return pickupPhone;
    }

    public void setPickupPhone(String pickupPhone) {
        this.pickupPhone = pickupPhone;
    }

    public String getPickupNotes() {
        return pickupNotes;
    }

    public void setPickupNotes(String pickupNotes) {
        this.pickupNotes = pickupNotes;
    }

    public String getDeliveryCompany() {
        return deliveryCompany;
    }

    public void setDeliveryCompany(String deliveryCompany) {
        this.deliveryCompany = deliveryCompany;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    public void setDeliveryCity(String deliveryCity) {
        this.deliveryCity = deliveryCity;
    }

    public String getDeliveryState() {
        return deliveryState;
    }

    public void setDeliveryState(String deliveryState) {
        this.deliveryState = deliveryState;
    }

    public String getDeliveryZip() {
        return deliveryZip;
    }

    public void setDeliveryZip(String deliveryZip) {
        this.deliveryZip = deliveryZip;
    }

    public double getDeliveryLatitude() {
        return deliveryLatitude;
    }

    public void setDeliveryLatitude(double deliveryLatitude) {
        this.deliveryLatitude = deliveryLatitude;
    }

    public double getDeliveryLongitude() {
        return deliveryLongitude;
    }

    public void setDeliveryLongitude(double deliveryLongitude) {
        this.deliveryLongitude = deliveryLongitude;
    }

    public long getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(long deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveryTimeWindow() {
        return deliveryTimeWindow;
    }

    public void setDeliveryTimeWindow(String deliveryTimeWindow) {
        this.deliveryTimeWindow = deliveryTimeWindow;
    }

    public String getDeliveryContact() {
        return deliveryContact;
    }

    public void setDeliveryContact(String deliveryContact) {
        this.deliveryContact = deliveryContact;
    }

    public String getDeliveryPhone() {
        return deliveryPhone;
    }

    public void setDeliveryPhone(String deliveryPhone) {
        this.deliveryPhone = deliveryPhone;
    }

    public String getDeliveryNotes() {
        return deliveryNotes;
    }

    public void setDeliveryNotes(String deliveryNotes) {
        this.deliveryNotes = deliveryNotes;
    }

    public String getCommodity() {
        return commodity;
    }

    public void setCommodity(String commodity) {
        this.commodity = commodity;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getPieces() {
        return pieces;
    }

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    public String getTrailerType() {
        return trailerType;
    }

    public void setTrailerType(String trailerType) {
        this.trailerType = trailerType;
    }

    public boolean isHazmat() {
        return hazmat;
    }

    public void setHazmat(boolean hazmat) {
        this.hazmat = hazmat;
    }

    public String getHazmatClass() {
        return hazmatClass;
    }

    public void setHazmatClass(String hazmatClass) {
        this.hazmatClass = hazmatClass;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getTotalMiles() {
        return totalMiles;
    }

    public void setTotalMiles(double totalMiles) {
        this.totalMiles = totalMiles;
    }

    public double getDeadheadMiles() {
        return deadheadMiles;
    }

    public void setDeadheadMiles(double deadheadMiles) {
        this.deadheadMiles = deadheadMiles;
    }

    public double getLoadedMiles() {
        return loadedMiles;
    }

    public void setLoadedMiles(double loadedMiles) {
        this.loadedMiles = loadedMiles;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getRatePerMile() {
        return ratePerMile;
    }

    public void setRatePerMile(double ratePerMile) {
        this.ratePerMile = ratePerMile;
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

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getActualPickupTime() {
        return actualPickupTime;
    }

    public void setActualPickupTime(long actualPickupTime) {
        this.actualPickupTime = actualPickupTime;
    }

    public long getActualDeliveryTime() {
        return actualDeliveryTime;
    }

    public void setActualDeliveryTime(long actualDeliveryTime) {
        this.actualDeliveryTime = actualDeliveryTime;
    }

    public double getCurrentLatitude() {
        return currentLatitude;
    }

    public void setCurrentLatitude(double currentLatitude) {
        this.currentLatitude = currentLatitude;
    }

    public double getCurrentLongitude() {
        return currentLongitude;
    }

    public void setCurrentLongitude(double currentLongitude) {
        this.currentLongitude = currentLongitude;
    }

    public String getEtaToDelivery() {
        return etaToDelivery;
    }

    public void setEtaToDelivery(String etaToDelivery) {
        this.etaToDelivery = etaToDelivery;
    }

    public String getBolNumber() {
        return bolNumber;
    }

    public void setBolNumber(String bolNumber) {
        this.bolNumber = bolNumber;
    }

    public String getPodNumber() {
        return podNumber;
    }

    public void setPodNumber(String podNumber) {
        this.podNumber = podNumber;
    }

    public String getRateConUrl() {
        return rateConUrl;
    }

    public void setRateConUrl(String rateConUrl) {
        this.rateConUrl = rateConUrl;
    }

    public String getBolUrl() {
        return bolUrl;
    }

    public void setBolUrl(String bolUrl) {
        this.bolUrl = bolUrl;
    }

    public String getPodUrl() {
        return podUrl;
    }

    public void setPodUrl(String podUrl) {
        this.podUrl = podUrl;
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
    public String getPickupLocation() {
        return pickupCity + ", " + pickupState;
    }

    public String getDeliveryLocation() {
        return deliveryCity + ", " + deliveryState;
    }

    public String getRouteDisplay() {
        return getPickupLocation() + " → " + getDeliveryLocation();
    }

    // Geospatial Data
    private double pickupLat;
    private double pickupLng;
    private double deliveryLat;
    private double deliveryLng;

    // Industrial Features
    private boolean requiresTeamDriver;
    private double estimatedFuelCost;
    private double estimatedTollCost;

    // Getters and Setters
    public double getPickupLat() {
        return pickupLat;
    }

    public void setPickupLat(double pickupLat) {
        this.pickupLat = pickupLat;
    }

    public double getPickupLng() {
        return pickupLng;
    }

    public void setPickupLng(double pickupLng) {
        this.pickupLng = pickupLng;
    }

    public double getDeliveryLat() {
        return deliveryLat;
    }

    public void setDeliveryLat(double deliveryLat) {
        this.deliveryLat = deliveryLat;
    }

    public double getDeliveryLng() {
        return deliveryLng;
    }

    public void setDeliveryLng(double deliveryLng) {
        this.deliveryLng = deliveryLng;
    }

    public boolean isRequiresTeamDriver() {
        return requiresTeamDriver;
    }

    public void setRequiresTeamDriver(boolean requiresTeamDriver) {
        this.requiresTeamDriver = requiresTeamDriver;
    }

    public double getEstimatedFuelCost() {
        return estimatedFuelCost;
    }

    public void setEstimatedFuelCost(double estimatedFuelCost) {
        this.estimatedFuelCost = estimatedFuelCost;
    }

    public double getEstimatedTollCost() {
        return estimatedTollCost;
    }

    public void setEstimatedTollCost(double estimatedTollCost) {
        this.estimatedTollCost = estimatedTollCost;
    }

    // Industrial Logic: Auto-calculate Profitability
    public double calculateProjectedProfit() {
        return rate - (estimatedFuelCost + estimatedTollCost + (totalMiles * 0.65)); // 0.65 is approx driver pay per
                                                                                     // mile
    }
}
