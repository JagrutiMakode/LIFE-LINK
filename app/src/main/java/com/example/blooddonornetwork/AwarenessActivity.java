package com.example.blooddonornetwork;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AwarenessActivity extends AppCompatActivity {

    RecyclerView rvVideos;
    ArrayList<VideoModel> videoList;
    VideoAdapter videoAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_awareness);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        rvVideos = findViewById(R.id.rvVideos);
        rvVideos.setLayoutManager(new LinearLayoutManager(this));

        videoList = new ArrayList<>();

        videoList.add(new VideoModel(
                R.drawable.blood_video,
                "Blood Donation Process",
                "2:30",
                R.raw.blood_process));

        videoList.add(new VideoModel(
                R.drawable.blood_video,
                "Benefits of Blood Donation",
                "1:45",
                R.raw.benefits_of_blood_donation));
        videoList.add(new VideoModel(
                R.drawable.blood_video,
                "Blood Donation Facts",
                "1:30",
                R.raw.blood_donation_facts));

        videoAdapter = new VideoAdapter(this, videoList);
        rvVideos.setAdapter(videoAdapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}