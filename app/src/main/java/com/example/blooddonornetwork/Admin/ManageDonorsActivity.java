package com.example.blooddonornetwork.Admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import androidx.appcompat.widget.SearchView;

public class ManageDonorsActivity extends AppCompatActivity {
    RecyclerView rvDonors;
    TextView tvTotalDonors;
    FloatingActionButton fabAddDonor;
    ArrayList<DonorModel> list;
    DonorAdapter adapter;
    SearchView searchDonor;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_donors);

        rvDonors = findViewById(R.id.rvDonors);
        tvTotalDonors = findViewById(R.id.tvTotalDonors);
        fabAddDonor = findViewById(R.id.fabAddDonor);
        searchDonor = findViewById(R.id.searchDonor);

        rvDonors.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        adapter = new DonorAdapter(this, list);
        rvDonors.setAdapter(adapter);

        databaseReference = FirebaseDatabase
                .getInstance()
                .getReference("Donors");

        fabAddDonor = findViewById(R.id.fabAddDonor);

        fabAddDonor.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ManageDonorsActivity.this,
                    AddDonorsActivity.class
            );
            startActivity(intent);
        });
        loadDonors();
        searchDonor.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterDonors(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterDonors(newText);
                return true;
            }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        loadDonors();
    }
    private void filterDonors(String text) {

        ArrayList<DonorModel> filteredList = new ArrayList<>();

        for (DonorModel donor : list) {

            if (donor.getDonorName().toLowerCase()
                    .contains(text.toLowerCase())) {

                filteredList.add(donor);
            }
        }

        adapter = new DonorAdapter(this, filteredList);
        rvDonors.setAdapter(adapter);
    }
    private void loadDonors() {

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                list.clear();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                    DonorModel donor = dataSnapshot.getValue(DonorModel.class);

                    if (donor != null) {
                        list.add(donor);
                    }
                }

                adapter.notifyDataSetChanged();

                tvTotalDonors.setText("Total Donors : " + list.size());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
}