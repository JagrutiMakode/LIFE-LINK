package com.example.blooddonornetwork;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etMobile,
            etBloodGroup, etCity,
            etPassword;

    Button btnRegister;
    FirebaseAuth auth;
    DatabaseReference databaseReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);
        etName = findViewById(R.id.etFullname);
        etEmail = findViewById(R.id.etemail);
        etMobile = findViewById(R.id.etmobile);
        etBloodGroup = findViewById(R.id.etBloodGroup);
        etCity = findViewById(R.id.etcity);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnreg);

        auth = FirebaseAuth.getInstance();

        databaseReference =
                FirebaseDatabase.getInstance().getReference("Users");

        btnRegister.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {

                if(etName.getText().toString().trim().isEmpty())
                {

                    etName.setError("Enter Full Name");
                }
                else if(etEmail.getText().toString().trim().isEmpty())
                {

                    etEmail.setError("Enter Email");
                }
                else if(!etEmail.getText().toString().contains("@"))
                {

                    etEmail.setError("Enter Valid Email");
                }
                else if(etMobile.getText().toString().trim().isEmpty())
                {

                    etMobile.setError("Enter Mobile Number");
                }
                else if(etMobile.getText().toString().length()!=10)
                {

                    etMobile.setError("Enter 10 Digit Mobile Number");
                }
                else if(etBloodGroup.getText().toString().trim().isEmpty())
                {

                    etBloodGroup.setError("Enter Blood Group");
                }
                else if(etCity.getText().toString().trim().isEmpty())
                {

                    etCity.setError("Enter City");
                }
                else if(etPassword.getText().toString().trim().isEmpty())
                {

                    etPassword.setError("Enter Password");
                }

                else if(etPassword.getText().toString().length()<8)
                {

                    etPassword.setError("Password must be 8 characters");

                }
                else{
                    String fullname = etName.getText().toString().trim();

                    String email = etEmail.getText().toString().trim();

                    String mobile = etMobile.getText().toString().trim();

                    String password = etPassword.getText().toString().trim();
                    String bloodGroup = etBloodGroup.getText().toString().trim();
                    String city = etCity.getText().toString().trim();

                    auth.createUserWithEmailAndPassword(email,password)
                            .addOnCompleteListener(task -> {

                                if(task.isSuccessful())
                                {
                                    String uid = auth.getCurrentUser().getUid();

                                    long currentTime = System.currentTimeMillis();

                                    UserModel user = new UserModel(uid, fullname, email, mobile,
                                            bloodGroup, city,
                                            "", "", "", "", "",
                                            "EMAIL", false, false,
                                            currentTime, currentTime
                                    );

                                    databaseReference.child(uid)
                                            .setValue(user)
                                            .addOnCompleteListener(task1 -> {

                                                if (task1.isSuccessful()) {


                                                    auth.getCurrentUser().sendEmailVerification()
                                                            .addOnCompleteListener(task2 -> {
                                                                if (task2.isSuccessful()) {
                                                                    Toast.makeText(RegisterActivity.this,

                                                                            "Registration Successful.\nVerification email has been sent.",

                                                                            Toast.LENGTH_LONG).show();

                                                                    Intent i = new Intent(RegisterActivity.this,
                                                                            activity_email_verification.class);
                                                                    startActivity(i);
                                                                    finish();
                                                                } else {
                                                                    Toast.makeText(RegisterActivity.this,
                                                                            task2.getException().getMessage(),
                                                                            Toast.LENGTH_SHORT).show();

                                                                }
                                                            });
                                                } else {
                                                    Toast.makeText(RegisterActivity.this,task1.getException().
                                                            getMessage(),Toast.LENGTH_SHORT).show();

                                                }
                                            });
                                }
                                else
                                {
                                    Toast.makeText(RegisterActivity.this,task.getException()
                                            .getMessage(),Toast.LENGTH_SHORT).show();
                                }
                            });
                }
            }
        });
    }
}