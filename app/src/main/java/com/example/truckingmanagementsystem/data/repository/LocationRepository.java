package com.example.truckingmanagementsystem.data.repository;

import android.location.Location;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.truckingmanagementsystem.data.local.entity.Truck;
import com.example.truckingmanagementsystem.utils.Constants;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Repository for handling real-time fleet location data.
 * Simulates GPS updates for demo purposes if no real backend is connected.
 */
@Singleton
public class LocationRepository {

    private final MutableLiveData<List<Truck>> fleetLocations = new MutableLiveData<>();
    private final Random random = new Random();

    @Inject
    public LocationRepository() {
        // Initialize with empty list
        fleetLocations.setValue(new ArrayList<>());
    }

    public LiveData<List<Truck>> getFleetLocations() {
        return fleetLocations;
    }

    /**
     * Simulates live movement of trucks for demonstration.
     * In production, this would fetch from Firebase/Websocket.
     */
    public void simulateFleetMovement(List<Truck> trucks) {
        List<Truck> updatedTrucks = new ArrayList<>();

        for (Truck truck : trucks) {
            if (Constants.TRUCK_STATUS_ON_TRIP.equals(truck.getStatus())) {
                // Determine direction (simplified)
                double latOffset = (random.nextDouble() - 0.5) * 0.01; // +/- ~0.5 mile
                double lngOffset = (random.nextDouble() - 0.5) * 0.01;

                truck.setLastLatitude(truck.getLastLatitude() + latOffset);
                truck.setLastLongitude(truck.getLastLongitude() + lngOffset);

                // Simulate speed based on movement
                // 0.01 deg is approx 69 miles/100 = 0.69 miles.
                // speed = distance / time.
                truck.setCurrentSpeed(55.0 + random.nextDouble() * 10); // 55-65 mph
            } else {
                truck.setCurrentSpeed(0);
            }
            updatedTrucks.add(truck);
        }

        fleetLocations.postValue(updatedTrucks);
    }

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        float[] results = new float[1];
        Location.distanceBetween(lat1, lon1, lat2, lon2, results);
        return results[0] / 1609.34; // Convert meters to miles
    }
}
