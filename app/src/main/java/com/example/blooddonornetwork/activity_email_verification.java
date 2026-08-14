package com.example.blooddonornetwork;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;

public class activity_email_verification extends AppCompatActivity {

    private TextView txtUserEmail, txtBackLogin,txtTimer;
    private Button btnResendEmail, btnRefresh;
    private FirebaseAuth auth;
    private FirebaseUser user;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_email_verification);
        txtUserEmail = findViewById(R.id.txtUserEmail);
        txtBackLogin = findViewById(R.id.txtBackLogin);
        btnResendEmail = findViewById(R.id.btnResendEmail);
        btnRefresh = findViewById(R.id.btnRefresh);
        txtTimer = findViewById(R.id.txtTimer);
        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();
        if (user == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        startResendTimer();

        txtUserEmail.setText(user.getEmail());

        btnResendEmail.setOnClickListener(v -> {

            user.sendEmailVerification()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(
                                    activity_email_verification.this, "Verification email sent successfully.",
                                    Toast.LENGTH_LONG).show();
                            startResendTimer();
                        } else {
                            Toast.makeText(
                                    activity_email_verification.this,task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });

        btnRefresh.setOnClickListener(v -> checkVerification());

        txtBackLogin.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(
                    activity_email_verification.this,
                    LoginActivity.class));
            finish();
        });
    }
    private void startResendTimer() {
        btnResendEmail.setEnabled(false);
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                btnResendEmail.setText("Resend (" + millisUntilFinished / 1000 + "s)");
                txtTimer.setText("Resend available in " + millisUntilFinished / 1000 + " sec");
            }
            @Override
            public void onFinish() {
                btnResendEmail.setEnabled(true);
                btnResendEmail.setText("Resend Verification Email");
                txtTimer.setText("You can resend the email now.");
            }
        }.start();
    }
    @Override
    protected void onResume() {
        super.onResume();
        checkVerification();
    }
    private void checkVerification() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null)
            return;
        currentUser.reload().addOnCompleteListener(task -> {
            if (!task.isSuccessful()) {
                Toast.makeText(
                        activity_email_verification.this,
                        "Unable to check verification status.",
                        Toast.LENGTH_SHORT).show();
                return;

            }
            if(currentUser.isEmailVerified()){
                String uid = currentUser.getUid();
                FirebaseDatabase.getInstance()
                        .getReference("Users")
                        .child(uid)
                        .child("emailVerified")
                        .setValue(true);
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(activity_email_verification.this, LoginActivity.class));
                finish();
            }
        });
    }
}