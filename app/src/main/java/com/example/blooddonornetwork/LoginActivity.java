package com.example.blooddonornetwork;

import static android.view.View.Z;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.ProfilingManager;
import android.preference.PreferenceManager;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.blooddonornetwork.Admin.AdminDashboardActivity;
import com.example.blooddonornetwork.Network.NetworkChangedListener;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.prefs.Preferences;

public class LoginActivity extends AppCompatActivity {
    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvRegister;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    FirebaseAuth auth;
    TextView tvForgetPassword;
    GoogleSignInClient googleSignInClient;
    DatabaseReference databaseReference;
    private static final  int RC_SIGN_IN=101;
    TextView txtGreeting;
    NetworkChangedListener networkChangedListener = new NetworkChangedListener();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txtGreeting = findViewById(R.id.txtGreeting);

        setGreeting();

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        tvRegister = findViewById(R.id.txtRegister);
        tvForgetPassword = findViewById(R.id.txtForget);

        auth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        Button btnGoogle = findViewById(R.id.btnGoogle);
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail().build();

        googleSignInClient = GoogleSignIn.getClient(this, gso);

        btnGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signInIntent = googleSignInClient.getSignInIntent();
                startActivityForResult(signInIntent, RC_SIGN_IN);
            }
        });

        tvForgetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                View dialogView = getLayoutInflater().inflate(R.layout.dialog_forget_password, null);
                EditText etResetEmail = dialogView.findViewById(R.id.etResetEmail);
                Button btnSend = dialogView.findViewById(R.id.btnSend);
                Button btnCancel = dialogView.findViewById(R.id.btnCancel);

                AlertDialog dialog = new AlertDialog.Builder(LoginActivity.this).setView(dialogView).create();
                dialog.show();

                btnCancel.setOnClickListener(v -> dialog.dismiss());
                btnSend.setOnClickListener(v -> {

                    String mail = etResetEmail.getText().toString().trim();
                    if (mail.isEmpty()) {
                        etResetEmail.setError("Enter Registered Email");
                        etResetEmail.requestFocus();
                        return;
                    }
                    auth.sendPasswordResetEmail(mail).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(LoginActivity.this, "Password reset link sent successfully.",
                                    Toast.LENGTH_LONG).show();
                            dialog.dismiss();
                        } else {
                            Toast.makeText(LoginActivity.this, task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
                });
            }
        });
        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser != null) {

            currentUser.reload().addOnCompleteListener(task -> {

                FirebaseUser user = auth.getCurrentUser();

                if (user == null)
                    return;

                if ("admin@gmail.com".equalsIgnoreCase(user.getEmail())) {

                    startActivity(new Intent(LoginActivity.this,
                            AdminDashboardActivity.class));
                    finish();

                }

                else {

                    if (user.isEmailVerified()) {

                        startActivity(new Intent(LoginActivity.this,
                                HomeActivity.class));
                        finish();

                    } else {

                        startActivity(new Intent(LoginActivity.this,
                                activity_email_verification.class));
                        finish();

                    }

                }

            });

            tvRegister.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
                    startActivity(i);
                }
            });
        }
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (email.isEmpty()) {
                    etUsername.setError("Enter Email");
                    etUsername.requestFocus();
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etUsername.setError("Enter Valid Email");
                    etUsername.requestFocus();
                } else if (password.isEmpty()) {
                    etPassword.setError("Enter Password");
                    etPassword.requestFocus();
                } else {

                    auth.signInWithEmailAndPassword(email, password)
                            .addOnCompleteListener(task -> {

                                if (task.isSuccessful()) {
                                    FirebaseUser user = auth.getCurrentUser();
                                    user.reload().addOnCompleteListener(task1 -> {
                                        if (user.getEmail().equalsIgnoreCase("admin@gmail.com")) {

                                            startActivity(new Intent(LoginActivity.this,
                                                    AdminDashboardActivity.class));
                                            finish();
                                            return;
                                        }
                                        if (user.isEmailVerified()) {
                                            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                                            finish();
                                        } else {
                                            startActivity(new
                                                    Intent(LoginActivity.this, activity_email_verification.class));
                                            finish();
                                        }
                                    });
                                } else {

                                    Toast.makeText(LoginActivity.this,
                                            task.getException().getMessage(),
                                            Toast.LENGTH_LONG).show();
                                }
                            });
                }
            }
        });
    }
    private void setGreeting() {

        Calendar calendar = Calendar.getInstance();

        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;


        if(hour >= 5 && hour < 12){

            greeting = "Good Morning 🌅";

        }
        else if(hour >= 12 && hour < 17){

            greeting = "Good Afternoon ☀️";

        }
        else if(hour >= 17 && hour < 21){

            greeting = "Good Evening 🌆";

        }
        else{

            greeting = "Good Night 🌙";

        }


        txtGreeting.setText(greeting);

    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == RC_SIGN_IN) {

            if (data == null) {
                Toast.makeText(
                        this,
                        "Google Sign-In cancelled",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            Task<GoogleSignInAccount> task =
                    GoogleSignIn.getSignedInAccountFromIntent(data);

            try {

                GoogleSignInAccount account =
                        task.getResult(ApiException.class);

                if (account != null && account.getIdToken() != null) {

                    firebaseAuthWithGoogle(account.getIdToken());

                } else {

                    Toast.makeText(
                            this,
                            "Google Sign-In failed: ID token is null",
                            Toast.LENGTH_LONG
                    ).show();
                }

            } catch (ApiException e) {

                Toast.makeText(
                        this,
                        "Google Sign-In failed: " + e.getStatusCode(),
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }


    private void firebaseAuthWithGoogle(String idToken)
    {
        AuthCredential credential= GoogleAuthProvider.getCredential(idToken,null);

        auth.signInWithCredential(credential).addOnCompleteListener(this,task -> {

            if(task.isSuccessful())

            {
               FirebaseUser user=auth.getCurrentUser();
               String uid=user.getUid();

               databaseReference.child(uid).get().addOnCompleteListener(task1 ->{
                  if(!task1.getResult().exists()){
                      UserModel model=new UserModel();
                      model.setFullName(user.getDisplayName());
                      model.setEmail(user.getEmail());
                      model.setMobile("");
                      model.setPhoto(user.getPhotoUrl()!=null?user.getPhotoUrl().toString():"");
                      model.setLoginType("Google");
                      model.setIsVerified(true);

                      databaseReference.child(uid).setValue(model);

                  }
                  Intent i=new Intent(LoginActivity.this, HomeActivity.class);
                  startActivity(i);
                  finish();
               });
           }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        IntentFilter intentFilter =
                new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);

        registerReceiver(networkChangedListener, intentFilter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            unregisterReceiver(networkChangedListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}