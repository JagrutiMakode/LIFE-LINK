package com.example.blooddonornetwork.Admin;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.blooddonornetwork.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class BloodRequestFormActivity extends AppCompatActivity {


    Toolbar toolbar;
    EditText etPatientName;
    EditText etBloodGroup;
    EditText etHospital;
    EditText etCity;
    EditText etUnits;
    EditText etMobile;
    Button btnSubmitRequest;
    DatabaseReference databaseReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_blood_request_form);
        toolbar = findViewById(R.id.toolbar);
        etPatientName = findViewById(R.id.etPatientName);
        etBloodGroup = findViewById(R.id.etBloodGroup);
        etHospital = findViewById(R.id.etHospital);
        etCity = findViewById(R.id.etCity);
        etUnits = findViewById(R.id.etUnits);
        etMobile = findViewById(R.id.etMobile);

        btnSubmitRequest =
                findViewById(R.id.btnSubmitRequest);

        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("BloodRequests");

        toolbar.setNavigationOnClickListener(v -> {
            finish();
        });
        btnSubmitRequest.setOnClickListener(v -> {
            String requestId =
                    databaseReference.push().getKey();

            String patientName =
                    etPatientName.getText().toString().trim();

            String bloodGroup =
                    etBloodGroup.getText().toString().trim();

            String hospital =
                    etHospital.getText().toString().trim();

            String city =
                    etCity.getText().toString().trim();

            String units =
                    etUnits.getText().toString().trim();

            String mobile =
                    etMobile.getText().toString().trim();

            if(patientName.isEmpty() ||
                    bloodGroup.isEmpty() ||
                    hospital.isEmpty() ||
                    city.isEmpty() ||
                    units.isEmpty() ||
                    mobile.isEmpty()){
                Toast.makeText(
                        this,
                        "Fill all details",
                        Toast.LENGTH_SHORT
                ).show();

                return;

            }
            BloodRequestModel model =
                    new BloodRequestModel(

                            requestId,
                            patientName,
                            bloodGroup,
                            hospital,
                            city,
                            units,
                            "Pending",
                            "27 July 2026",
                            mobile

                    );
            databaseReference
                    .child(requestId)
                    .setValue(model)
                    .addOnSuccessListener(unused -> {


                        Toast.makeText(
                                this,
                                "Request Added Successfully",
                                Toast.LENGTH_SHORT
                        ).show();



                        finish();


                    })
                    .addOnFailureListener(e -> {


                        Toast.makeText(
                                this,
                                e.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();


                    });
        });


    }

}