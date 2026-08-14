package com.example.blooddonornetwork;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;


public class EmergencyFragment extends Fragment {

    Spinner spBloodGroup;
    EditText etHospital, etLocation, etContact;
    Button btnEmergency;

    public EmergencyFragment() {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_emergency, container, false);

        spBloodGroup = view.findViewById(R.id.spBloodGroup);
        etHospital = view.findViewById(R.id.etHospital);
        etLocation = view.findViewById(R.id.etLocation);
        etContact = view.findViewById(R.id.etContact);
        btnEmergency = view.findViewById(R.id.btnEmergency);

        String[] bloodGroups = {
                "Select Blood Group",
                "A+",
                "A-",
                "B+",
                "B-",
                "O+",
                "O-",
                "AB+",
                "AB-"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                bloodGroups
        );

        spBloodGroup.setAdapter(adapter);

        btnEmergency.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String bloodGroup = spBloodGroup.getSelectedItem().toString();
                String hospital = etHospital.getText().toString().trim();
                String location = etLocation.getText().toString().trim();
                String contact = etContact.getText().toString().trim();

                if (bloodGroup.equals("Select Blood Group")) {
                    Toast.makeText(getContext(), "Please select a blood group", Toast.LENGTH_SHORT).show();
                }
                else if (TextUtils.isEmpty(hospital)) {
                    etHospital.setError("Enter hospital name");
                }
                else if (TextUtils.isEmpty(location)) {
                    etLocation.setError("Enter hospital location");
                }
                else if (TextUtils.isEmpty(contact)) {
                    etContact.setError("Enter contact number");
                }
                else {

                    Toast.makeText(getContext(),
                            "Emergency request submitted!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:108"));
                    startActivity(intent);
                }
            }
        });

        return view;
    }
}