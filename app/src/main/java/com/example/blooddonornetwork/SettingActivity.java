package com.example.blooddonornetwork;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;

import androidx.biometric.BiometricPrompt;
import androidx.appcompat.widget.SwitchCompat;



import com.google.android.material.bottomsheet.BottomSheetDialog;

public class SettingActivity extends AppCompatActivity {
    Toolbar toolbar;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    private static final String THEME_KEY = "theme";
    TextView txtLangauge;
    SwitchCompat switchAppLock;
    AppLockPreference appLockPreference;
    BiometricHelper biometricHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        int theme = preferences.getInt(
                THEME_KEY, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        AppCompatDelegate.setDefaultNightMode(theme);

        super.onCreate(savedInstanceState);
        // Toast.makeText(this, "Setting Created", Toast.LENGTH_SHORT).show();
        setContentView(R.layout.activity_setting);


        switchAppLock = findViewById(R.id.switchAppLock);

        appLockPreference = new AppLockPreference(this);
        biometricHelper = new BiometricHelper(this);

        switchAppLock.setChecked(appLockPreference.isAppLockEnabled());

        switchAppLock.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                enableAppLock();
            } else {
                disableAppLock();
            }
        });

        editor = preferences.edit();
        toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("settings");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        txtLangauge = findViewById(R.id.txtlanguage);
        txtLangauge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i=new Intent(SettingActivity.this,LanguageActivity.class);
                startActivity(i);

//                showLangaugeBottomSheet();
            }
        });
        TextView txtShareApp = findViewById(R.id.txtshare);

        txtShareApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");

                String shareMessage = "Check out my Blood Donor Network App!\n\n"
                        + "Download it from Play Store:\n"
                        + "https://play.google.com/store/apps/details?id=com.example.blooddonornetwork";

                shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);

                startActivity(Intent.createChooser(shareIntent, "Share App"));
            }
        });

        TextView txtTheme = findViewById(R.id.txttheme);
        TextView txtRateUs = findViewById(R.id.txtrate);
        txtRateUs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_VIEW);

                intent.setData(android.net.Uri.parse(
                        "https://play.google.com/store/apps/details?id=com.example.blooddonornetwork"
                ));

                startActivity(intent);
            }
        });
        txtTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showThemeBottomSheet();
            }
        });
    }
//    private void showLangaugeBottomSheet() {
//        BottomSheetDialog dialog = new BottomSheetDialog(this);
//        View view = LayoutInflater.from(this)
//                .inflate(R.layout.bottom_sheet_langauge, null);
//        dialog.setContentView(view);
//        TextView txtlanEnglish=view.findViewById(R.id.txtEnglish);
//        TextView txtlanUrdu=view.findViewById(R.id.txtUrdu);
//        TextView txtlanHindi=view.findViewById(R.id.txtHindi);
//        TextView txtlanMarathi=view.findViewById(R.id.txtMarathi);
//        TextView txtlanTamil=view.findViewById(R.id.txtTamil);
//        TextView txtlanGujarati=view.findViewById(R.id.txtGujarati);
//
//        txtlanEnglish.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("en");
//                dialog.dismiss();
//            }
//        });
//        txtlanHindi.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("hi");
//                dialog.dismiss();
//            }
//        });
//        txtlanMarathi.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("mr");
//                dialog.dismiss();
//            }
//        });
//        txtlanTamil.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("ta");
//                dialog.dismiss();
//            }
//        });
//        txtlanGujarati.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("gu");
//                dialog.dismiss();
//            }
//        });
//        txtlanUrdu.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                setLocale("ur");
//                dialog.dismiss();
//            }
//        });
//        dialog.show();
//    }

    private void setLocale(String en)
    {
        LocaleListCompat localeListCompat=LocaleListCompat.forLanguageTags(en);
        AppCompatDelegate.setApplicationLocales(localeListCompat);
    }

    private void showThemeBottomSheet() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);

        View view = LayoutInflater.from(this)
                .inflate(R.layout.bottom_sheat_theme, null);


        dialog.setContentView(view);

        RadioGroup radioGroup = view.findViewById(R.id.themeRadioGroup);

        RadioButton rbDark = view.findViewById(R.id.rbdark);
        RadioButton rblight = view.findViewById(R.id.rblight);
        RadioButton rbsystem = view.findViewById(R.id.sysdef);

        int theme = preferences.getInt(
                SettingActivity.THEME_KEY, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

        switch (theme) {
            case AppCompatDelegate.MODE_NIGHT_NO:
                rblight.setChecked(true);
                break;
            case AppCompatDelegate.MODE_NIGHT_YES:
                rbDark.setChecked(true);
                break;
            default:
                rbsystem.setChecked(true);
                break;
        }
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                    if (checkedId == R.id.rblight) {
                        editor.putInt(THEME_KEY, AppCompatDelegate.MODE_NIGHT_NO);
                    } else if (checkedId == R.id.rbdark) {
                        editor.putInt(THEME_KEY, AppCompatDelegate.MODE_NIGHT_YES);
                    } else if (checkedId == R.id.sysdef) {
                        editor.putInt(THEME_KEY, AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                    }
                    editor.apply();
                    int selectedTheme = preferences.getInt(
                            THEME_KEY,
                            AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                    );

                    AppCompatDelegate.setDefaultNightMode(selectedTheme);
                    dialog.dismiss();
                    finish();
                    startActivity(getIntent());
                }
            });
        dialog.show();
    }
    private void enableAppLock() {

        if (!biometricHelper.checkBiometricAvailable()) {
            Toast.makeText(this,
                    "Fingerprint not available",
                    Toast.LENGTH_SHORT).show();

            switchAppLock.setChecked(false);
            return;
        }

        biometricHelper.authenticate(new BiometricPrompt.AuthenticationCallback() {

            @Override
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);

                appLockPreference.setAppLock(true);

                Toast.makeText(SettingActivity.this,
                        "App Lock Enabled",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();

                switchAppLock.setChecked(false);

                Toast.makeText(SettingActivity.this,
                        "Wrong Fingerprint",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAuthenticationError(int errorCode,
                                              CharSequence errString) {

                super.onAuthenticationError(errorCode, errString);

                switchAppLock.setChecked(false);

                Toast.makeText(SettingActivity.this,
                        errString,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void disableAppLock() {

        appLockPreference.setAppLock(false);

        Toast.makeText(this,
                "App Lock Disabled",
                Toast.LENGTH_SHORT).show();
    }
    @Override protected void onDestroy() {
        super.onDestroy(); Toast.makeText(this, "Setting Destroyed", Toast.LENGTH_SHORT).show();
    }

}