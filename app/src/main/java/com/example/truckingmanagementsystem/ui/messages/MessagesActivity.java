package com.example.truckingmanagementsystem.ui.messages;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityListBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

import java.util.ArrayList;
import java.util.List;

public class MessagesActivity extends BaseActivity {

    private ActivityListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Messages", true);

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        // Demo Conversations
        List<Conversation> conversations = new ArrayList<>();
        conversations.add(new Conversation("John Driver", "Got it. Loading now...", "10:30 AM", 2));
        conversations.add(new Conversation("Sarah Smith", "Delivered! Uploading POD...", "Yesterday", 0));
        conversations.add(new Conversation("Dispatch Alerts", "New load available in TX", "Monday", 1));

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(new ConversationAdapter(conversations));
    }

    // Simple Data Class
    static class Conversation {
        String name, lastMessage, time;
        int unread;

        Conversation(String n, String l, String t, int u) {
            name = n;
            lastMessage = l;
            time = t;
            unread = u;
        }
    }

    // Simple Adapter
    class ConversationAdapter extends RecyclerView.Adapter<ConversationAdapter.VH> {
        private final List<Conversation> items;

        ConversationAdapter(List<Conversation> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_conversation, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Conversation c = items.get(position);
            holder.name.setText(c.name);
            holder.last.setText(c.lastMessage);
            holder.time.setText(c.time);
            holder.unread.setVisibility(c.unread > 0 ? View.VISIBLE : View.GONE);
            holder.unread.setText(String.valueOf(c.unread));

            holder.itemView.setOnClickListener(v -> {
                startActivity(new Intent(MessagesActivity.this, ChatActivity.class));
            });
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        class VH extends RecyclerView.ViewHolder {
            TextView name, last, time, unread;

            VH(View v) {
                super(v);
                name = v.findViewById(R.id.tvContactName);
                last = v.findViewById(R.id.tvLastMessage);
                time = v.findViewById(R.id.tvTime);
                unread = v.findViewById(R.id.tvUnreadCount);
            }
        }
    }
}
