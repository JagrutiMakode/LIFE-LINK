package com.example.blooddonornetwork.Admin;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.blooddonornetwork.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


import java.util.ArrayList;


public class BloodRequestsActivity extends AppCompatActivity {

    Toolbar toolbar;
    RecyclerView recyclerBloodRequests;
    TextView tvTotalRequests;
    TextView tvPendingRequests;
    Button btnRequestBlood;
    ArrayList<BloodRequestModel> requestList;
    BloodRequestAdapter adapter;
    DatabaseReference databaseReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_blood_requests);

        toolbar = findViewById(R.id.toolbar);

        recyclerBloodRequests =
                findViewById(R.id.recyclerBloodRequests);

        tvTotalRequests =
                findViewById(R.id.tvTotalRequests);

        tvPendingRequests =
                findViewById(R.id.tvPendingRequests);

        btnRequestBlood =
                findViewById(R.id.btnRequestBlood);
        toolbar.setNavigationOnClickListener(v -> {
            finish();
        });
        recyclerBloodRequests.setLayoutManager(
                new LinearLayoutManager(this)
        );
        requestList = new ArrayList<>();
        adapter = new BloodRequestAdapter(
                this,
                requestList
        );

        recyclerBloodRequests.setAdapter(adapter);
        databaseReference =
                FirebaseDatabase.getInstance()
                        .getReference("BloodRequests");
        loadRequests();
        btnRequestBlood.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BloodRequestsActivity.this,
                    BloodRequestFormActivity.class
            );

            startActivity(intent);

            Toast.makeText(
                    this,
                    "Create Request Screen",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
    private void loadRequests(){


        databaseReference.addValueEventListener(
                new ValueEventListener() {


                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {


                        requestList.clear();


                        int pending = 0;



                        for(DataSnapshot data : snapshot.getChildren()){


                            BloodRequestModel model =
                                    data.getValue(
                                            BloodRequestModel.class
                                    );



                            if(model != null){


                                model.setRequestId(
                                        data.getKey()
                                );


                                requestList.add(model);



                                if(model.getStatus()
                                        .equalsIgnoreCase("Pending")){


                                    pending++;

                                }
                            }
                        }
                        tvTotalRequests.setText(
                                String.valueOf(requestList.size())
                        );


                        tvPendingRequests.setText(
                                String.valueOf(pending)
                        );



                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {


                        Toast.makeText(
                                BloodRequestsActivity.this,
                                error.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

}