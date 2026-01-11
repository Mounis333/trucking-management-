package com.example.truckingmanagementsystem.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;

import java.util.List;

public class GeofenceBroadcastReceiver extends BroadcastReceiver {

    private static final String TAG = "GeofenceReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        GeofencingEvent geofencingEvent = GeofencingEvent.fromIntent(intent);
        if (geofencingEvent.hasError()) {
            Log.e(TAG, "Geofencing Error: " + geofencingEvent.getErrorCode());
            return;
        }

        int geofenceTransition = geofencingEvent.getGeofenceTransition();

        if (geofenceTransition == Geofence.GEOFENCE_TRANSITION_ENTER ||
                geofenceTransition == Geofence.GEOFENCE_TRANSITION_EXIT) {

            List<Geofence> triggeringGeofences = geofencingEvent.getTriggeringGeofences();

            // In a real app, we would look up the Request ID (which contains Load ID)
            // and update the Load status in the database.
            for (Geofence geofence : triggeringGeofences) {
                String requestId = geofence.getRequestId();
                Log.d(TAG, "Geofence Transition: " + geofenceTransition + " for ID: " + requestId);

                String transitionType = (geofenceTransition == Geofence.GEOFENCE_TRANSITION_ENTER) ? "Arrived at"
                        : "Departed from";
                Toast.makeText(context, "Truck " + transitionType + " " + requestId, Toast.LENGTH_LONG).show();
            }
        }
    }
}
