package com.example.blooddonornetwork;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.blooddonornetwork.Admin.AdminDashboardActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


import androidx.biometric.BiometricPrompt;

public class SplashActivity extends AppCompatActivity {

    ImageView ivlogo;
    TextView tvtitle,tvsubtitle;
    Animation fadeinanim;
    Animation fadeoutanim;
    Animation bounceanim;

    AppLockPreference appLockPreference;
    BiometricHelper biometricHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        appLockPreference = new AppLockPreference(this);
        biometricHelper = new BiometricHelper(this);

        ivlogo=findViewById(R.id.ivLogo);
        tvtitle=findViewById(R.id.tvTitle);
        tvsubtitle=findViewById(R.id.tvSubtitle);

        fadeinanim= AnimationUtils.loadAnimation(SplashActivity.this,R.anim.fade_in);
        ivlogo.setAnimation(fadeinanim);

        fadeoutanim=AnimationUtils.loadAnimation(SplashActivity.this,R.anim.fade_out);
        tvtitle.setAnimation(fadeoutanim);

        bounceanim=AnimationUtils.loadAnimation(SplashActivity.this,R.anim.bounce);
        tvsubtitle.setAnimation(bounceanim);


        Handler h = new Handler();

        h.postDelayed(() -> {

            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

            if (user == null) {

                boolean onboardingCompleted =
                        getSharedPreferences("LIFE_LINK_PREFS", MODE_PRIVATE)
                                .getBoolean("onboarding_completed", false);

                if (!onboardingCompleted) {

                    startActivity(new Intent(
                            SplashActivity.this,
                            OnboardingActivity.class
                    ));

                } else {

                    startActivity(new Intent(
                            SplashActivity.this,
                            LoginActivity.class
                    ));
                }

                finish();
                return;
            }

            user.reload().addOnCompleteListener(task -> {

                FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

                if (currentUser == null) {

                    startActivity(new Intent(SplashActivity.this,
                            LoginActivity.class));

                    finish();
                    return;
                }

                if ("admin@gmail.com".equalsIgnoreCase(currentUser.getEmail())) {

                    checkAppLock(() -> {
                        startActivity(new Intent(
                                SplashActivity.this,
                                AdminDashboardActivity.class));
                        finish();
                    });

                    return;
                }

                if (currentUser.isEmailVerified()) {

                    checkAppLock(() -> {
                        startActivity(new Intent(SplashActivity.this,
                                HomeActivity.class));
                        finish();
                    });
                } else {
                    checkAppLock(() -> {
                        startActivity(new Intent(
                                SplashActivity.this,
                                activity_email_verification.class));
                        finish();
                    });

                }
            });

        }, 3000);

    }
    private void checkAppLock(Runnable nextAction) {

        if (appLockPreference.isAppLockEnabled()
                && appLockPreference.isLockRequired()) {

            biometricHelper.authenticate(
                    new BiometricPrompt.AuthenticationCallback() {

                        @Override
                        public void onAuthenticationSucceeded(
                                BiometricPrompt.AuthenticationResult result) {

                            super.onAuthenticationSucceeded(result);

                            appLockPreference.setLockRequired(false);

                            nextAction.run();
                        }

                        @Override
                        public void onAuthenticationError(
                                int errorCode,
                                CharSequence errString) {

                            super.onAuthenticationError(errorCode, errString);

                            finish();
                        }

                        @Override
                        public void onAuthenticationFailed() {

                            super.onAuthenticationFailed();

                            finish();
                        }
                    });

        } else {

            nextAction.run();
        }
    }
}