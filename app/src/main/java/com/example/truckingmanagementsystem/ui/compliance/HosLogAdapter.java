package com.example.truckingmanagementsystem.ui.compliance;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.data.local.entity.HosLog;
import com.example.truckingmanagementsystem.databinding.ItemHosLogBinding;
import com.example.truckingmanagementsystem.utils.Constants;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HosLogAdapter extends ListAdapter<HosLog, HosLogAdapter.LogViewHolder> {

    public HosLogAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<HosLog> DIFF_CALLBACK = new DiffUtil.ItemCallback<HosLog>() {
        @Override
        public boolean areItemsTheSame(@NonNull HosLog oldItem, @NonNull HosLog newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull HosLog oldItem, @NonNull HosLog newItem) {
            return oldItem.getStatus().equals(newItem.getStatus()) &&
                    oldItem.getStartTime() == newItem.getStartTime();
        }
    };

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemHosLogBinding binding = ItemHosLogBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new LogViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class LogViewHolder extends RecyclerView.ViewHolder {
        private final ItemHosLogBinding binding;
        private final SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a", Locale.US);

        public LogViewHolder(ItemHosLogBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(HosLog log) {
            binding.tvStatus.setText(log.getStatus());
            binding.tvTime.setText(timeFormat.format(new Date(log.getStartTime())));

            // Format Duration (min -> Xh Ym)
            long m = log.getDurationMinutes();
            binding.tvDuration.setText(String.format("%dh %02dm", m / 60, m % 60));

            binding.tvLocation.setText(log.getLocation());

            // Set Color based on Status
            int colorRes = R.color.text_secondary;
            if (Constants.HOS_STATUS_DRIVING.equals(log.getStatus())) {
                colorRes = R.color.success;
            } else if (Constants.HOS_STATUS_ON_DUTY.equals(log.getStatus())) {
                colorRes = R.color.warning;
            } else if (Constants.HOS_STATUS_OFF_DUTY.equals(log.getStatus())) {
                colorRes = R.color.text_secondary_light;
            } else if (Constants.HOS_STATUS_SLEEPER.equals(log.getStatus())) {
                colorRes = R.color.primary;
            }

            binding.vStatusColor.setBackgroundColor(ContextCompat.getColor(binding.getRoot().getContext(), colorRes));
        }
    }
}
