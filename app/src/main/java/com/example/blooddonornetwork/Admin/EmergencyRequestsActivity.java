package com.example.blooddonornetwork.Admin;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.blooddonornetwork.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public class EmergencyRequestsActivity extends AppCompatActivity {

    Toolbar toolbar;

    EditText etPatientName;
    EditText etBloodGroup;
    EditText etUnits;
    EditText etHospital;
    EditText etCity;
    EditText etMobile;

    Spinner spEmergencyLevel;

    Button btnSubmitEmergency;

    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_requests);

        toolbar = findViewById(R.id.toolbar);

        etPatientName = findViewById(R.id.etPatientName);
        etBloodGroup = findViewById(R.id.etBloodGroup);
        etUnits = findViewById(R.id.etUnits);
        etHospital = findViewById(R.id.etHospital);
        etCity = findViewById(R.id.etCity);
        etMobile = findViewById(R.id.etMobile);

        spEmergencyLevel = findViewById(R.id.spEmergencyLevel);

        btnSubmitEmergency = findViewById(R.id.btnSubmitEmergency);

        toolbar.setNavigationOnClickListener(v -> finish());

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("EmergencyRequests");

        String[] levels = {
                "Select Emergency Level",
                "Critical",
                "High",
                "Medium",
                "Low"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                levels
        );

        spEmergencyLevel.setAdapter(adapter);

        btnSubmitEmergency.setOnClickListener(v -> saveEmergencyRequest());
    }

    private void saveEmergencyRequest() {

        String patientName = etPatientName.getText().toString().trim();
        String bloodGroup = etBloodGroup.getText().toString().trim();
        String units = etUnits.getText().toString().trim();
        String hospital = etHospital.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();

        String emergencyLevel =
                spEmergencyLevel.getSelectedItem().toString();

        if (TextUtils.isEmpty(patientName)) {
            etPatientName.setError("Enter Patient Name");
            return;
        }

        if (TextUtils.isEmpty(bloodGroup)) {
            etBloodGroup.setError("Enter Blood Group");
            return;
        }

        if (TextUtils.isEmpty(units)) {
            etUnits.setError("Enter Units");
            return;
        }

        if (TextUtils.isEmpty(hospital)) {
            etHospital.setError("Enter Hospital Name");
            return;
        }

        if (TextUtils.isEmpty(city)) {
            etCity.setError("Enter City");
            return;
        }

        if (TextUtils.isEmpty(mobile)) {
            etMobile.setError("Enter Mobile Number");
            return;
        }

        if (emergencyLevel.equals("Select Emergency Level")) {
            Toast.makeText(this,
                    "Select Emergency Level",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String requestId = databaseReference.push().getKey();

        String currentDate = new SimpleDateFormat(
                "dd MMM yyyy",
                Locale.getDefault())
                .format(new Date());

        HashMap<String, Object> map = new HashMap<>();

        map.put("requestId", requestId);
        map.put("patientName", patientName);
        map.put("bloodGroup", bloodGroup);
        map.put("units", units);
        map.put("hospital", hospital);
        map.put("city", city);
        map.put("mobile", mobile);
        map.put("emergencyLevel", emergencyLevel);
        map.put("status", "Pending");
        map.put("requestDate", currentDate);

        databaseReference.child(requestId)
                .setValue(map)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            EmergencyRequestsActivity.this,
                            "Emergency Request Submitted Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    clearFields();

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                EmergencyRequestsActivity.this,
                                e.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show());

    }

    private void clearFields() {

        etPatientName.setText("");
        etBloodGroup.setText("");
        etUnits.setText("");
        etHospital.setText("");
        etCity.setText("");
        etMobile.setText("");

        spEmergencyLevel.setSelection(0);

    }
}