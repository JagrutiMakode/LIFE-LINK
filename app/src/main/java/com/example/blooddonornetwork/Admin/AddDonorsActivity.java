package com.example.blooddonornetwork.Admin;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.widget.Toast;

import com.example.blooddonornetwork.R;
import com.example.blooddonornetwork.utils.SupabaseHelper;
import com.example.blooddonornetwork.utils.UploadCallback;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddDonorsActivity extends AppCompatActivity {

    ImageView ivDonor, ivCamera;

    TextInputEditText etDonorName;
    TextInputEditText etMobile;
    TextInputEditText etCity;
    TextInputEditText etAddress;

    AutoCompleteTextView actBloodGroup;

    AppCompatButton btnAddDonor;

    DatabaseReference databaseReference;

    Uri imageUri;

    ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            imageUri = uri;
                            ivDonor.setImageURI(uri);
                        }
                    });

    String[] bloodGroups = {
            "A+",
            "A-",
            "B+",
            "B-",
            "AB+",
            "AB-",
            "O+",
            "O-"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_donor);

        ivDonor = findViewById(R.id.ivDonor);
        ivCamera = findViewById(R.id.ivCamera);

        etDonorName = findViewById(R.id.etDonorName);
        etMobile = findViewById(R.id.etMobile);
        etCity = findViewById(R.id.etCity);
        etAddress = findViewById(R.id.etAddress);

        actBloodGroup = findViewById(R.id.actBloodGroup);

        btnAddDonor = findViewById(R.id.btnAddDonor);

        databaseReference = FirebaseDatabase
                .getInstance()
                .getReference("Donors");

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        bloodGroups);

        actBloodGroup.setAdapter(adapter);



        ivCamera.setOnClickListener(v -> {
            galleryLauncher.launch("image/*");
        });



        btnAddDonor.setOnClickListener(v -> {
            validateData();
        });

    }


    private void validateData() {

        String donorName = etDonorName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String bloodGroup = actBloodGroup.getText().toString().trim();

        if (donorName.isEmpty()) {
            etDonorName.setError("Enter Donor Name");
            return;
        }

        if (mobile.isEmpty()) {
            etMobile.setError("Enter Mobile Number");
            return;
        }

        if (bloodGroup.isEmpty()) {
            actBloodGroup.setError("Select Blood Group");
            return;
        }

        if (city.isEmpty()) {
            etCity.setError("Enter City");
            return;
        }

        if (address.isEmpty()) {
            etAddress.setError("Enter Address");
            return;
        }

        if (imageUri == null) {
            Toast.makeText(this, "Select Donor Image", Toast.LENGTH_SHORT).show();
            return;
        }
        Toast.makeText(this, "Validation Passed", Toast.LENGTH_SHORT).show();
        uploadDonorImage();

    }


    private void uploadDonorImage() {
        Toast.makeText(this, "Uploading Image...", Toast.LENGTH_SHORT).show();
        btnAddDonor.setEnabled(false);

        SupabaseHelper.uploadImage(
                this,
                imageUri,
                new UploadCallback() {

                    @Override
                    public void onSuccess(String imageUrl) {

                        runOnUiThread(() -> {

                            Toast.makeText(
                                    AddDonorsActivity.this,
                                    "Image Uploaded",
                                    Toast.LENGTH_SHORT
                            ).show();

                            saveDonor(imageUrl);

                        });

                    }


                    @Override
                    public void onFaliure(String message) {
                        runOnUiThread(() -> {
                        btnAddDonor.setEnabled(true);

                        Toast.makeText(
                                AddDonorsActivity.this,
                                message,
                                Toast.LENGTH_SHORT
                        ).show();
                    });
                    }
                });
    }

    private void saveDonor(String imageUrl) {
        Toast.makeText(this, "Saving Donor...", Toast.LENGTH_SHORT).show();
        String donorId = databaseReference.push().getKey();

        String donorName = etDonorName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String bloodGroup = actBloodGroup.getText().toString().trim();

        DonorModel donor = new DonorModel(
                donorId,
                donorName,
                bloodGroup,
                mobile,
                city,
                address,
                imageUrl
        );

        databaseReference
                .child(donorId)
                .setValue(donor)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            AddDonorsActivity.this,
                            "Donor Added Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    clearFields();

                    btnAddDonor.setEnabled(true);

                })
                .addOnFailureListener(e -> {

                    btnAddDonor.setEnabled(true);

                    Toast.makeText(
                            AddDonorsActivity.this,
                            e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();
                });
    }

    private void clearFields() {

        etDonorName.setText("");
        etMobile.setText("");
        etCity.setText("");
        etAddress.setText("");
        actBloodGroup.setText("");

        imageUri = null;
        ivDonor.setImageResource(R.drawable.ic_profile);
    }
}