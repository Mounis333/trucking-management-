package com.example.truckingmanagementsystem.ui.reports;

import android.os.Bundle;
import android.widget.Toast;

import androidx.core.content.ContextCompat;

import com.example.truckingmanagementsystem.R;
import com.example.truckingmanagementsystem.databinding.ActivityScorecardBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.example.truckingmanagementsystem.utils.SafetyScorecard;

public class ScorecardActivity extends BaseActivity {

    private ActivityScorecardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScorecardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(null, "My Safety Scorecard", true);

        loadDemoData();
    }

    private void loadDemoData() {
        // Generate random realistic stats
        SafetyScorecard.DriverStats stats = SafetyScorecard.generateRandomStats();

        // Calculate
        int score = SafetyScorecard.calculateScore(stats);
        String grade = SafetyScorecard.getGrade(score);

        // Bind to UI
        binding.tvScore.setText(String.valueOf(score));
        binding.tvGrade.setText("Grade: " + grade);

        binding.tvHardBrakes.setText(String.valueOf(stats.hardBrakingEvents));
        binding.tvSpeeding.setText(String.valueOf(stats.speedingEvents));

        // Color Logic
        int scoreColor = R.color.success;
        if (score < 70)
            scoreColor = R.color.error;
        else if (score < 85)
            scoreColor = R.color.warning;

        binding.tvScore.setTextColor(ContextCompat.getColor(this, scoreColor));

        binding.btnImprove.setOnClickListener(v -> Toast
                .makeText(this, "Tip: Reduce speed on curves to avoid Hard Braking.", Toast.LENGTH_LONG).show());
    }
}
