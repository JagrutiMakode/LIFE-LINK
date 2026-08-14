package com.example.blooddonornetwork;

import android.content.Context;

import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

import java.util.concurrent.Executor;

public class BiometricHelper {

    private Context context;

    public BiometricHelper(Context context) {
        this.context = context;
    }

    public boolean checkBiometricAvailable() {

        BiometricManager biometricManager = BiometricManager.from(context);

        int result = biometricManager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_WEAK
        );

        return result == BiometricManager.BIOMETRIC_SUCCESS;
    }

    public void authenticate(BiometricPrompt.AuthenticationCallback callback) {

        Executor executor = ContextCompat.getMainExecutor(context);

        BiometricPrompt biometricPrompt = new BiometricPrompt(
                (FragmentActivity) context,
                executor,
                callback
        );

        BiometricPrompt.PromptInfo promptInfo =
                new BiometricPrompt.PromptInfo.Builder()
                        .setTitle("Unlock Application")
                        .setSubtitle("Use fingerprint to continue")
                        .setNegativeButtonText("Cancel")
                        .build();

        biometricPrompt.authenticate(promptInfo);
    }
}