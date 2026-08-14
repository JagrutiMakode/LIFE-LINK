package com.example.blooddonornetwork.Admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.blooddonornetwork.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;


public class AnalyticsActivity extends AppCompatActivity {

    MaterialToolbar toolbar;

    TextView tvUsers;
    TextView tvDonors;
    TextView tvRequests;
    TextView tvEmergency;

    BarChart barChart;
    int usersCount = 0;
    int donorsCount = 0;
    int requestsCount = 0;
    int emergencyCount = 0;
    TextView tvPending;
    TextView tvCompleted;
    CardView cardDonors;
    CardView cardBloodRequests;
    CardView cardEmergency;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics);


        toolbar = findViewById(R.id.toolbar);

        toolbar.setNavigationOnClickListener(v -> finish());


        tvUsers = findViewById(R.id.tvUsers);
        tvDonors = findViewById(R.id.tvDonors);
        tvRequests = findViewById(R.id.tvRequests);
        tvEmergency = findViewById(R.id.tvEmergency);
        tvPending = findViewById(R.id.tvPending);
        tvCompleted = findViewById(R.id.tvCompleted);
        barChart = findViewById(R.id.barChart);
        cardDonors = findViewById(R.id.cardDonors);
        cardDonors.setOnClickListener(v -> {
            Intent intent = new Intent(AnalyticsActivity.this, ManageDonorsActivity.class);
            startActivity(intent);
        });

        cardBloodRequests = findViewById(R.id.cardBloodRequests);
        cardEmergency = findViewById(R.id.cardEmergency);

        cardBloodRequests.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AnalyticsActivity.this,
                    BloodRequestsActivity.class
            );

            startActivity(intent);

        });


        cardEmergency.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AnalyticsActivity.this,
                    EmergencyRequestsActivity.class
            );

            startActivity(intent);

        });
        loadUsers();
        loadDonors();
        loadBloodRequests();
        loadEmergencyRequests();

    }


    private void loadUsers(){

        FirebaseDatabase.getInstance()
                .getReference("Users")
                .addValueEventListener(new ValueEventListener() {

                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        tvUsers.setText(
                                String.valueOf(snapshot.getChildrenCount())
                        );
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }

    private void loadDonors(){

        FirebaseDatabase.getInstance()
                .getReference("Donors")
                .addValueEventListener(new ValueEventListener() {

                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        donorsCount = (int) snapshot.getChildrenCount();

                        tvDonors.setText(String.valueOf(donorsCount));

                        updateChart(usersCount, donorsCount, requestsCount, emergencyCount);
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }
    private void loadBloodRequests(){

        FirebaseDatabase.getInstance()
                .getReference("BloodRequests")
                .addValueEventListener(new ValueEventListener() {

                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        int pending = 0;
                        int completed = 0;

                        for(DataSnapshot ds : snapshot.getChildren()){

                            String status =
                                    ds.child("status")
                                            .getValue(String.class);


                            if(status != null){

                                if(status.equalsIgnoreCase("Pending")){
                                    pending++;
                                }


                                if(status.equalsIgnoreCase("Completed")
                                        || status.equalsIgnoreCase("Approved")){

                                    completed++;

                                }
                            }
                        }
                        if (tvRequests == null) {
                            throw new RuntimeException("tvRequests is NULL");
                        }

                        if (tvPending == null) {
                            throw new RuntimeException("tvPending is NULL");
                        }

                        if (tvCompleted == null) {
                            throw new RuntimeException("tvCompleted is NULL");
                        }

                        requestsCount = (int) snapshot.getChildrenCount();
                        tvRequests.setText(String.valueOf(snapshot.getChildrenCount()));
                        updateChart(usersCount, donorsCount, requestsCount, emergencyCount);

                        tvPending.setText(String.valueOf(pending));
                        tvCompleted.setText(String.valueOf(completed));
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }
    private void loadEmergencyRequests(){

        FirebaseDatabase.getInstance()
                .getReference("EmergencyRequests")
                .addValueEventListener(new ValueEventListener() {

                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {

                        emergencyCount = (int) snapshot.getChildrenCount();

                        tvEmergency.setText(String.valueOf(emergencyCount));

                        updateChart(usersCount, donorsCount, requestsCount, emergencyCount);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

    }
    private void updateChart(int users, int donors, int requests, int emergency) {

        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, users));
        entries.add(new BarEntry(1, donors));
        entries.add(new BarEntry(2, requests));
        entries.add(new BarEntry(3, emergency));

        BarDataSet dataSet = new BarDataSet(entries, "Analytics");
        dataSet.setColors(
                getResources().getColor(android.R.color.holo_red_dark),
                getResources().getColor(android.R.color.holo_green_dark),
                getResources().getColor(android.R.color.holo_orange_dark),
                getResources().getColor(android.R.color.holo_blue_dark)
        );
        dataSet.setValueTextSize(12f);

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.5f);

        barChart.setData(data);

        barChart.setFitBars(true);

        barChart.getDescription().setEnabled(false);

        barChart.getLegend().setEnabled(false);

        barChart.getAxisRight().setEnabled(false);

        barChart.getAxisLeft().setAxisMinimum(0);

        barChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);

        barChart.getXAxis().setDrawGridLines(false);

        barChart.getAxisLeft().setDrawGridLines(true);

        barChart.animateY(1500);

        barChart.invalidate();
        ArrayList<String> labels = new ArrayList<>();
        labels.add("Users");
        labels.add("Donors");
        labels.add("Requests");
        labels.add("Emergency");

        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);

        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(false);

        barChart.animateY(1000);
        barChart.invalidate();
    }

}