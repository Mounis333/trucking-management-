package com.example.truckingmanagementsystem.ui.fleet;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.entity.Driver;
import com.example.truckingmanagementsystem.databinding.ItemDriverBinding;
import com.example.truckingmanagementsystem.utils.Constants;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter for Driver items
 */
public class DriverAdapter extends RecyclerView.Adapter<DriverAdapter.DriverViewHolder> {

    private List<Driver> drivers = new ArrayList<>();
    private final OnDriverClickListener listener;

    public interface OnDriverClickListener {
        void onDriverClick(Driver driver);
    }

    public DriverAdapter(OnDriverClickListener listener) {
        this.listener = listener;
    }

    public void setDrivers(List<Driver> drivers) {
        this.drivers = drivers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DriverViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDriverBinding binding = ItemDriverBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new DriverViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DriverViewHolder holder, int position) {
        holder.bind(drivers.get(position));
    }

    @Override
    public int getItemCount() {
        return drivers.size();
    }

    class DriverViewHolder extends RecyclerView.ViewHolder {
        private final ItemDriverBinding binding;

        DriverViewHolder(ItemDriverBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Driver driver) {
            binding.tvDriverName.setText(driver.getFirstName() + " " + driver.getLastName());
            binding.tvCdlInfo.setText("CDL: " + driver.getCdlNumber());
            binding.tvHoursAvailable.setText(String.format("%.1f hrs available", driver.getHoursAvailable()));
            binding.tvStatus.setText(driver.getStatus());

            // Status color
            int statusColor;
            switch (driver.getStatus()) {
                case Constants.DRIVER_STATUS_AVAILABLE:
                    statusColor = R.color.status_available;
                    break;
                case Constants.DRIVER_STATUS_DRIVING:
                    statusColor = R.color.status_on_trip;
                    break;
                case Constants.DRIVER_STATUS_ON_DUTY:
                    statusColor = R.color.status_in_transit;
                    break;
                case Constants.DRIVER_STATUS_OFF_DUTY:
                    statusColor = R.color.text_secondary_light;
                    break;
                case Constants.DRIVER_STATUS_SLEEPER:
                    statusColor = R.color.status_maintenance;
                    break;
                default:
                    statusColor = R.color.text_secondary_light;
            }
            binding.tvStatus.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            binding.getRoot().getContext().getColor(statusColor)));

            binding.getRoot().setOnClickListener(v -> listener.onDriverClick(driver));
        }
    }
}
