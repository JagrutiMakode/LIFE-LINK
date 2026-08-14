package com.example.blooddonornetwork.Admin;

import android.os.Bundle;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.blooddonornetwork.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditDonorActivity extends AppCompatActivity {
    String donorId;
    private String imageUrl;
    DatabaseReference databaseReference;
    TextInputEditText etDonorName;
    TextInputEditText etMobile;
    TextInputEditText etCity;
    TextInputEditText etAddress;

    AutoCompleteTextView actBloodGroup;

    ImageView ivDonor;
    Button btnUpdateDonor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_donor);
        donorId = getIntent().getStringExtra("donorId");

        ivDonor = findViewById(R.id.ivDonor);

        etDonorName = findViewById(R.id.etDonorName);
        etMobile = findViewById(R.id.etMobile);
        etCity = findViewById(R.id.etCity);
        etAddress = findViewById(R.id.etAddress);

        actBloodGroup = findViewById(R.id.actBloodGroup);
        btnUpdateDonor = findViewById(R.id.btnUpdateDonor);

        databaseReference = FirebaseDatabase
                .getInstance()
                .getReference("Donors");

        loadDonorData();
        btnUpdateDonor = findViewById(R.id.btnUpdateDonor);

        btnUpdateDonor.setOnClickListener(v -> {

            updateDonor();

        });
    }
    private void loadDonorData() {

        databaseReference.child(donorId)
                .get()
                .addOnSuccessListener(snapshot -> {

                    if(snapshot.exists()) {

                        DonorModel donor = snapshot.getValue(DonorModel.class);

                        if (donor != null) {

                            etDonorName.setText(donor.getDonorName());
                            etMobile.setText(donor.getMobile());
                            etCity.setText(donor.getCity());
                            etAddress.setText(donor.getAddress());
                            actBloodGroup.setText(donor.getBloodGroup());

                            if(donor.getImageUrl() != null && !donor.getImageUrl().isEmpty()) {

                                Glide.with(EditDonorActivity.this)
                                        .load(donor.getImageUrl())
                                        .placeholder(R.drawable.ic_profile)
                                        .into(ivDonor);

                            }

                        }
                    }
                })
                .addOnFailureListener(e -> {

                    Toast.makeText(
                            this,
                            e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();

                });
    }
    private void updateDonor() {

        String name = etDonorName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String bloodGroup = actBloodGroup.getText().toString().trim();


        databaseReference.child(donorId)
                .child("donorName")
                .setValue(name);

        databaseReference.child(donorId)
                .child("mobile")
                .setValue(mobile);

        databaseReference.child(donorId)
                .child("city")
                .setValue(city);

        databaseReference.child(donorId)
                .child("address")
                .setValue(address);

        databaseReference.child(donorId)
                .child("bloodGroup")
                .setValue(bloodGroup)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            EditDonorActivity.this,
                            "Donor Updated Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                })
                .addOnFailureListener(e -> {

                    Toast.makeText(
                            EditDonorActivity.this,
                            e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();

                });
    }
}