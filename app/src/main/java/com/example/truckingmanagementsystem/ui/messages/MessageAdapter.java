package com.example.truckingmanagementsystem.ui.messages;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.data.local.entity.Message;
import com.example.truckingmanagementsystem.databinding.ItemMessageBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MessageAdapter extends ListAdapter<Message, MessageAdapter.MessageViewHolder> {

    public MessageAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Message> DIFF_CALLBACK = new DiffUtil.ItemCallback<Message>() {
        @Override
        public boolean areItemsTheSame(@NonNull Message o, @NonNull Message n) {
            return o.getId().equals(n.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Message o, @NonNull Message n) {
            return o.getContent().equals(n.getContent());
        }
    };

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMessageBinding binding = ItemMessageBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new MessageViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {
        private final ItemMessageBinding binding;
        private final SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm a", Locale.US);

        public MessageViewHolder(ItemMessageBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Message message) {
            String time = timeFormat.format(new Date(message.getTimestamp()));

            if (message.isSentByMe()) {
                binding.layoutSent.setVisibility(View.VISIBLE);
                binding.layoutReceived.setVisibility(View.GONE);
                binding.tvMessageSent.setText(message.getContent());
                binding.tvTimeSent.setText(time);
            } else {
                binding.layoutSent.setVisibility(View.GONE);
                binding.layoutReceived.setVisibility(View.VISIBLE);
                binding.tvMessageReceived.setText(message.getContent());
                binding.tvTimeReceived.setText(time);
                binding.tvSenderName.setText(message.getSenderName());
            }
        }
    }
}
