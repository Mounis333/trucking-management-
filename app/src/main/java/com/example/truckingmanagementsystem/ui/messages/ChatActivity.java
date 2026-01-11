package com.example.truckingmanagementsystem.ui.messages;

import android.os.Bundle;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.truckingmanagementsystem.data.local.entity.Message;
import com.example.truckingmanagementsystem.databinding.ActivityChatBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends BaseActivity {

    private ActivityChatBinding binding;
    private MessageAdapter adapter;
    private List<Message> messages = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChatBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // setupToolbar(binding.toolbar, "Chat", true);

        setupRecyclerView();
        loadDemoMessages();
        setupSendButton();
    }

    private void setupRecyclerView() {
        adapter = new MessageAdapter();
        LinearLayoutManager llm = new LinearLayoutManager(this);
        llm.setStackFromEnd(true); // Start from bottom
        binding.rvMessages.setLayoutManager(llm);
        binding.rvMessages.setAdapter(adapter);
    }

    private void loadDemoMessages() {
        // Demo Conversation
        Message m1 = new Message();
        m1.setContent("Hi, I'm at the pickup location.");
        m1.setSenderName("John Driver");
        m1.setTimestamp(System.currentTimeMillis() - 120000);
        m1.setSentByMe(false);

        Message m2 = new Message();
        m2.setContent("Great! The shipper should have your paperwork ready.");
        m2.setTimestamp(System.currentTimeMillis() - 60000);
        m2.setSentByMe(true);

        Message m3 = new Message();
        m3.setContent("Got it. Loading now, ETA to delivery is 4 hours.");
        m3.setSenderName("John Driver");
        m3.setTimestamp(System.currentTimeMillis() - 30000);
        m3.setSentByMe(false);

        messages.add(m1);
        messages.add(m2);
        messages.add(m3);

        adapter.submitList(new ArrayList<>(messages));
    }

    private void setupSendButton() {
        binding.btnSend.setOnClickListener(v -> {
            String text = binding.etMessage.getText().toString().trim();
            if (!text.isEmpty()) {
                Message newMessage = new Message();
                newMessage.setContent(text);
                newMessage.setTimestamp(System.currentTimeMillis());
                newMessage.setSentByMe(true);

                messages.add(newMessage);
                adapter.submitList(new ArrayList<>(messages));
                binding.rvMessages.scrollToPosition(messages.size() - 1);
                binding.etMessage.setText("");
            }
        });

        binding.btnAttach
                .setOnClickListener(v -> Toast.makeText(this, "Open camera to take photo", Toast.LENGTH_SHORT).show());
    }
}
