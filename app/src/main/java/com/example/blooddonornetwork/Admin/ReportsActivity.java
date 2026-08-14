package com.example.blooddonornetwork.Admin;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;

import java.util.ArrayList;

public class ReportsActivity extends AppCompatActivity {

    Toolbar toolbar;

    RecyclerView recyclerReports;

    ReportAdapter adapter;

    ArrayList<ReportModel> reportList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        toolbar = findViewById(R.id.toolbar);
        recyclerReports = findViewById(R.id.recyclerReports);

        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerReports.setLayoutManager(
                new LinearLayoutManager(this)
        );

        reportList = new ArrayList<>();

        adapter = new ReportAdapter(reportList);

        recyclerReports.setAdapter(adapter);

        loadReports();
    }

    private void loadReports() {

        reportList.clear();

        reportList.add(new ReportModel(
                "Rahul Sharma",
                "A+",
                "Blood Request Report",
                "City Hospital",
                "Nagpur",
                "9876543210",
                "Approved",
                "28 July 2026"
        ));

        reportList.add(new ReportModel(
                "Priya Verma",
                "O+",
                "Emergency Report",
                "Apollo Hospital",
                "Pune",
                "9876543211",
                "Pending",
                "27 July 2026"
        ));

        reportList.add(new ReportModel(
                "Amit Kumar",
                "B-",
                "Blood Request Report",
                "AIIMS",
                "Delhi",
                "9876543212",
                "Rejected",
                "26 July 2026"
        ));

        adapter.notifyDataSetChanged();
    }
}