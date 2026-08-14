package com.example.blooddonornetwork;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import com.example.blooddonornetwork.utils.SupabaseHelper;
import com.example.blooddonornetwork.utils.UploadCallback;

import androidx.annotation.NonNull;

import com.google.firebase.database.ValueEventListener;

import com.google.firebase.database.DataSnapshot;

import de.hdodenhof.circleimageview.CircleImageView;

public class MyProfileActivity extends AppCompatActivity {
    CircleImageView ivProfile;
    ImageView ivCamera;

    TextInputEditText etName, etEmail, etMobile, etGender;
    TextInputEditText etDOB, etAddress, etCity, etState, etBio;

    AppCompatButton btnSave;

    FirebaseAuth auth;
    DatabaseReference databaseReference;

    private Uri imageUri;
    boolean isEditMode = false;

    ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            imageUri = uri;
                            ivProfile.setImageURI(uri);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_my_profile);
        ivProfile = findViewById(R.id.ivProfile);
        ivCamera = findViewById(R.id.ivCamera);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        etGender = findViewById(R.id.etGender);
        etDOB = findViewById(R.id.etDOB);
        etAddress = findViewById(R.id.etAddress);
        etCity = findViewById(R.id.etCity);
        etState = findViewById(R.id.etState);
        etBio = findViewById(R.id.etBio);

        btnSave = findViewById(R.id.btnSave);

        auth = FirebaseAuth.getInstance();

        databaseReference = FirebaseDatabase.getInstance()
                .getReference("Users")
                .child(auth.getCurrentUser().getUid());

        disableFields();

        loadProfile();

        btnSave.setOnClickListener(v -> {
            if (!isEditMode) {
                enableFields();
            } else {
                updateProfile();
            }
        });

        ivCamera.setOnClickListener(v -> {
            if (isEditMode) {
                galleryLauncher.launch("image/*");
            } else {
                Toast.makeText(this,
                        "Click Edit Profile First",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProfile() {
        String fullname = etName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String gender = etGender.getText().toString().trim();
        String dob = etDOB.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String city = etCity.getText().toString().trim();
        String state = etState.getText().toString().trim();
        String bio = etBio.getText().toString().trim();

        if (fullname.isEmpty()) {
            etName.setError("Enter Full Name");
            return;
        }

        if (mobile.isEmpty()) {
            etMobile.setError("Enter Mobile Number");
            return;
        }

        if (mobile.length() != 10) {
            etMobile.setError("Enter Valid Mobile Number");
            return;
        }

        if (imageUri != null) {
            uploadProfileImage();
        } else {
            updateWithoutImage();
        }

    }

    private void uploadProfileImage() {
        Toast.makeText(
                this,
                "Uploading Image...",
                Toast.LENGTH_SHORT
        ).show();


        SupabaseHelper.uploadImage(
                MyProfileActivity.this,
                imageUri,
                new UploadCallback() {

                    @Override
                    public void onSuccess(String imageUrl) {

                        runOnUiThread(() -> {

                            databaseReference.get()
                                    .addOnSuccessListener(snapshot -> {

                                        if (snapshot.exists()) {

                                            UserModel user =
                                                    snapshot.getValue(UserModel.class);

                                            if (user != null) {

                                                user.setFullName(
                                                        etName.getText().toString().trim()
                                                );

                                                user.setMobile(
                                                        etMobile.getText().toString().trim()
                                                );

                                                user.setGender(
                                                        etGender.getText().toString().trim()
                                                );

                                                user.setDob(
                                                        etDOB.getText().toString().trim()
                                                );

                                                user.setAddress(
                                                        etAddress.getText().toString().trim()
                                                );

                                                user.setCity(
                                                        etCity.getText().toString().trim()
                                                );

                                                user.setState(
                                                        etState.getText().toString().trim()
                                                );

                                                user.setBio(
                                                        etBio.getText().toString().trim()
                                                );

                                                user.setPhoto(imageUrl);
                                                user.setUpdatedAt(
                                                        System.currentTimeMillis()
                                                );


                                                databaseReference.setValue(user)
                                                        .addOnSuccessListener(unused -> {

                                                            Toast.makeText(
                                                                    MyProfileActivity.this,
                                                                    "Profile Updated Successfully",
                                                                    Toast.LENGTH_SHORT
                                                            ).show();

                                                            imageUri = null;

                                                            disableFields();

                                                            loadProfile();

                                                        })
                                                        .addOnFailureListener(e -> {

                                                            Toast.makeText(
                                                                    MyProfileActivity.this,
                                                                    e.getMessage(),
                                                                    Toast.LENGTH_SHORT
                                                            ).show();

                                                        });
                                            }
                                        }

                                    });
                        });
                    }


                    @Override
                    public void onFaliure(String error) {

                        runOnUiThread(() -> {

                            Toast.makeText(
                                    MyProfileActivity.this,
                                    error,
                                    Toast.LENGTH_LONG
                            ).show();

                        });
                    }
                }
        );

    }

    private void updateWithoutImage() {
        databaseReference.get().addOnSuccessListener(snapshot -> {

            if (snapshot.exists()) {

                UserModel user = snapshot.getValue(UserModel.class);

                if (user != null) {

                    // Update editable fields
                    user.setFullName(etName.getText().toString().trim());
                    user.setMobile(etMobile.getText().toString().trim());
                    user.setGender(etGender.getText().toString().trim());
                    user.setDob(etDOB.getText().toString().trim());
                    user.setAddress(etAddress.getText().toString().trim());
                    user.setCity(etCity.getText().toString().trim());
                    user.setState(etState.getText().toString().trim());
                    user.setBio(etBio.getText().toString().trim());
                    user.setUpdatedAt(System.currentTimeMillis());

                    databaseReference.setValue(user)
                            .addOnSuccessListener(unused -> {

                                Toast.makeText(
                                        MyProfileActivity.this,
                                        "Profile Updated Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                                disableFields();
                                loadProfile();

                            })
                            .addOnFailureListener(e -> {

                                Toast.makeText(
                                        MyProfileActivity.this,
                                        e.getMessage(),
                                        Toast.LENGTH_SHORT
                                ).show();

                            });
                }
            }

        }).addOnFailureListener(e -> {

            Toast.makeText(
                    MyProfileActivity.this,
                    e.getMessage(),
                    Toast.LENGTH_SHORT
            ).show();

        });
    }

    private void loadProfile() {
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (snapshot.exists()) {

                    UserModel user = snapshot.getValue(UserModel.class);

                    if (user != null) {

                        etName.setText(user.getFullName());
                        etEmail.setText(user.getEmail());
                        etMobile.setText(user.getMobile());
                        etGender.setText(user.getGender());
                        etDOB.setText(user.getDob());
                        etAddress.setText(user.getAddress());
                        etCity.setText(user.getCity());
                        etState.setText(user.getState());
                        etBio.setText(user.getBio());

                        if (user.getPhoto() != null && !user.getPhoto().isEmpty()) {

                            Glide.with(MyProfileActivity.this)
                                    .load(user.getPhoto())
                                    .placeholder(R.drawable.profile)
                                    .error(R.drawable.profile)
                                    .into(ivProfile);

                        } else {

                            ivProfile.setImageResource(R.drawable.profile);

                        }
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                Toast.makeText(MyProfileActivity.this,
                        error.getMessage(),
                        Toast.LENGTH_SHORT).show();

            }
        });

    }

    private void enableFields() {
        etName.setEnabled(true);

        // Email should never be editable
        etEmail.setEnabled(false);

        etMobile.setEnabled(true);
        etGender.setEnabled(true);
        etDOB.setEnabled(true);
        etAddress.setEnabled(true);
        etCity.setEnabled(true);
        etState.setEnabled(true);
        etBio.setEnabled(true);

        ivCamera.setVisibility(View.VISIBLE);

        btnSave.setText("Update Profile");

        isEditMode = true;

    }

    private void disableFields() {
        etName.setEnabled(false);
        etEmail.setEnabled(false);
        etMobile.setEnabled(false);
        etGender.setEnabled(false);
        etDOB.setEnabled(false);
        etAddress.setEnabled(false);
        etCity.setEnabled(false);
        etState.setEnabled(false);
        etBio.setEnabled(false);

        ivCamera.setVisibility(View.GONE);

        btnSave.setText("Edit Profile");

        isEditMode = false;

    }
}
