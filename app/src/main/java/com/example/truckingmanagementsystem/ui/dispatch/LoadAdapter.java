package com.example.truckingmanagementsystem.ui.dispatch;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.data.local.entity.Load;
import com.example.truckingmanagementsystem.databinding.ItemLoadBinding;

import java.util.ArrayList;
import java.util.List;

public class LoadAdapter extends RecyclerView.Adapter<LoadAdapter.LoadViewHolder> {

    private List<Load> loads = new ArrayList<>();

    public void submitList(List<Load> newLoads) {
        this.loads = newLoads;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LoadViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLoadBinding binding = ItemLoadBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new LoadViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LoadViewHolder holder, int position) {
        holder.bind(loads.get(position));
    }

    @Override
    public int getItemCount() {
        return loads.size();
    }

    static class LoadViewHolder extends RecyclerView.ViewHolder {
        private final ItemLoadBinding binding;

        public LoadViewHolder(ItemLoadBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Load load) {
            binding.tvLoadNumber.setText("Load #" + load.getLoadNumber());
            binding.tvStatus.setText(load.getStatus());

            String origin = load.getPickupCity() + ", " + load.getPickupState();
            String dest = load.getDeliveryCity() + ", " + load.getDeliveryState();

            binding.tvOrigin.setText(origin);
            binding.tvDestination.setText(dest);
        }
    }
}
