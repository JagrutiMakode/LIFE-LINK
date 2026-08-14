package com.example.blooddonornetwork;

import android.content.Context;
import android.content.SharedPreferences;

public class AppLockPreference {

    private static final String PREF_NAME = "AppLockPreference";
    private static final String APP_LOCK_KEY = "APP_LOCK_ENABLED";
    private static final String LOCK_REQUIRED = "LOCK_REQUIRED";

    private SharedPreferences sharedPreferences;

    public AppLockPreference(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setAppLock(boolean status) {
        sharedPreferences.edit().putBoolean(APP_LOCK_KEY, status).apply();
    }

    public boolean isAppLockEnabled() {
        return sharedPreferences.getBoolean(APP_LOCK_KEY, false);
    }

    public void setLockRequired(boolean value) {
        sharedPreferences.edit().putBoolean(LOCK_REQUIRED, value).apply();
    }

    public boolean isLockRequired() {
        return sharedPreferences.getBoolean(LOCK_REQUIRED, false);
    }
}