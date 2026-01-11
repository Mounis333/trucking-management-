package com.example.truckingmanagementsystem.ui.fleet;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.entity.Truck;
import com.example.truckingmanagementsystem.databinding.ItemTruckBinding;
import com.example.truckingmanagementsystem.utils.Constants;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter for Truck items
 */
public class TruckAdapter extends RecyclerView.Adapter<TruckAdapter.TruckViewHolder> {

    private List<Truck> trucks = new ArrayList<>();
    private final OnTruckClickListener listener;

    public interface OnTruckClickListener {
        void onTruckClick(Truck truck);
    }

    public TruckAdapter(OnTruckClickListener listener) {
        this.listener = listener;
    }

    public void setTrucks(List<Truck> trucks) {
        this.trucks = trucks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TruckViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTruckBinding binding = ItemTruckBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new TruckViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TruckViewHolder holder, int position) {
        holder.bind(trucks.get(position));
    }

    @Override
    public int getItemCount() {
        return trucks.size();
    }

    class TruckViewHolder extends RecyclerView.ViewHolder {
        private final ItemTruckBinding binding;

        TruckViewHolder(ItemTruckBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Truck truck) {
            binding.tvUnitNumber.setText("Unit #" + truck.getUnitNumber());
            binding.tvMakeModel.setText(truck.getMake() + " " + truck.getModel() + " (" + truck.getYear() + ")");
            binding.tvMileage.setText(String.format("%,.0f mi", truck.getCurrentMileage()));
            binding.tvStatus.setText(truck.getStatus());

            // Status color
            int statusColor;
            switch (truck.getStatus()) {
                case Constants.TRUCK_STATUS_AVAILABLE:
                    statusColor = R.color.status_available;
                    break;
                case Constants.TRUCK_STATUS_ON_TRIP:
                    statusColor = R.color.status_on_trip;
                    break;
                case Constants.TRUCK_STATUS_MAINTENANCE:
                    statusColor = R.color.status_maintenance;
                    break;
                case Constants.TRUCK_STATUS_OUT_OF_SERVICE:
                    statusColor = R.color.status_out_of_service;
                    break;
                default:
                    statusColor = R.color.text_secondary_light;
            }
            binding.tvStatus.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                            binding.getRoot().getContext().getColor(statusColor)));

            binding.getRoot().setOnClickListener(v -> listener.onTruckClick(truck));
        }
    }
}
