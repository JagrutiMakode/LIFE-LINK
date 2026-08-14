package com.example.blooddonornetwork.Admin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;

import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {

    RecyclerView rvDashboard;
    ArrayList<DashboardModel> list;
    DashboardAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        rvDashboard = findViewById(R.id.rvDashboard);

        rvDashboard.setLayoutManager(new GridLayoutManager(this, 2));

        list = new ArrayList<>();

        list.add(new DashboardModel(
                R.drawable.ic_manage_donars,
                "Manage Donors"));

        list.add(new DashboardModel(
                R.drawable.ic_blood_request,
                "Blood Requests"));

        list.add(new DashboardModel(
                R.drawable.emergency_icon,
                "Emergency Requests"));

        list.add(new DashboardModel(
                R.drawable.ic_analytics,
                "Analytics"));

        list.add(new DashboardModel(
                R.drawable.ic_reports,
                "Reports"));

        list.add(new DashboardModel(
                R.drawable.ic_logout,
                "Logout"));

        adapter = new DashboardAdapter(this, list);
        rvDashboard.setAdapter(adapter);
    }
}