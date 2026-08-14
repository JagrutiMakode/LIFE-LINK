package com.example.blooddonornetwork.Admin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.blooddonornetwork.R;

public class PatientReportActivity extends AppCompatActivity {

    Toolbar toolbar;
    TextView tvPatientName,
            tvBloodGroup,
            tvReportType,
            tvStatus,
            tvHospital,
            tvCity,
            tvMobile,
            tvDate;

    Button btnDownloadPdf;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_report);


        toolbar = findViewById(R.id.toolbar);

        tvPatientName = findViewById(R.id.tvPatientName);
        tvBloodGroup = findViewById(R.id.tvBloodGroup);
        tvReportType = findViewById(R.id.tvReportType);
        tvStatus = findViewById(R.id.tvStatus);
        tvHospital = findViewById(R.id.tvHospital);
        tvCity = findViewById(R.id.tvCity);
        tvMobile = findViewById(R.id.tvMobile);
        tvDate = findViewById(R.id.tvDate);


        btnDownloadPdf = findViewById(R.id.btnDownloadPdf);
        toolbar.setNavigationOnClickListener(v -> finish());

        String name = getIntent().getStringExtra("patientName");
        String blood = getIntent().getStringExtra("bloodGroup");
        String hospital = getIntent().getStringExtra("hospital");
        String city = getIntent().getStringExtra("city");
        String mobile = getIntent().getStringExtra("mobile");
        String status = getIntent().getStringExtra("status");
        String date = getIntent().getStringExtra("requestDate");


        tvPatientName.setText(name);
        tvBloodGroup.setText(blood);
        tvHospital.setText(hospital);
        tvCity.setText(city);
        tvMobile.setText(mobile);
        tvStatus.setText(status);
        tvDate.setText(date);

        tvReportType.setText("Blood Request Report");


        btnDownloadPdf.setOnClickListener(v -> {

            Toast.makeText(
                    PatientReportActivity.this,
                    "PDF Report Downloaded Successfully",
                    Toast.LENGTH_LONG
            ).show();

        });
    }
}