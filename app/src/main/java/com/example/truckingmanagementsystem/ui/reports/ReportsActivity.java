package com.example.truckingmanagementsystem.ui.reports;

import android.graphics.Color;
import android.os.Bundle;

import com.example.truckingmanagementsystem.databinding.ActivityReportsBinding;
import com.example.truckingmanagementsystem.ui.base.BaseActivity;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.List;

public class ReportsActivity extends BaseActivity {

    private ActivityReportsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReportsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar(binding.toolbar, "Reports & Analytics", true);

        setupRevenueChart();
        setupMilesChart();
        setupSafetyChart();
    }

    private void setupRevenueChart() {
        LineChart chart = binding.chartRevenue;

        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry(0, 12000));
        entries.add(new Entry(1, 15000));
        entries.add(new Entry(2, 11000));
        entries.add(new Entry(3, 18000));
        entries.add(new Entry(4, 22000));
        entries.add(new Entry(5, 19000));

        LineDataSet dataSet = new LineDataSet(entries, "Revenue ($)");
        dataSet.setColor(Color.parseColor("#1a237e"));
        dataSet.setCircleColor(Color.parseColor("#1a237e"));
        dataSet.setLineWidth(2f);
        dataSet.setDrawFilled(true);
        dataSet.setFillColor(Color.parseColor("#1a237e"));
        dataSet.setFillAlpha(50);

        LineData lineData = new LineData(dataSet);
        chart.setData(lineData);
        chart.getDescription().setEnabled(false);
        chart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        chart.animateX(1000);
        chart.invalidate();
    }

    private void setupMilesChart() {
        BarChart chart = binding.chartMiles;

        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 450)); // Mon
        entries.add(new BarEntry(1, 520)); // Tue
        entries.add(new BarEntry(2, 480)); // Wed
        entries.add(new BarEntry(3, 600)); // Thu
        entries.add(new BarEntry(4, 550)); // Fri
        entries.add(new BarEntry(5, 200)); // Sat
        entries.add(new BarEntry(6, 100)); // Sun

        BarDataSet dataSet = new BarDataSet(entries, "Miles Driven");
        dataSet.setColor(Color.parseColor("#ff6f00"));

        BarData barData = new BarData(dataSet);
        chart.setData(barData);
        chart.getDescription().setEnabled(false);
        chart.animateY(1000);
        chart.invalidate();
    }

    private void setupSafetyChart() {
        PieChart chart = binding.chartSafety;

        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(60f, "A Grade"));
        entries.add(new PieEntry(25f, "B Grade"));
        entries.add(new PieEntry(10f, "C Grade"));
        entries.add(new PieEntry(5f, "D/F Risk"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(
                Color.parseColor("#4caf50"),
                Color.parseColor("#2196f3"),
                Color.parseColor("#ff9800"),
                Color.parseColor("#f44336"));
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        PieData pieData = new PieData(dataSet);
        chart.setData(pieData);
        chart.getDescription().setEnabled(false);
        chart.setHoleRadius(40f);
        chart.setTransparentCircleRadius(45f);
        chart.animateY(1000);
        chart.invalidate();
    }
}
