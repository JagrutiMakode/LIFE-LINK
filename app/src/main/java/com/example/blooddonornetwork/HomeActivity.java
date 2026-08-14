package com.example.blooddonornetwork;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.blooddonornetwork.Network.NetworkChangedListener;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity implements
        BottomNavigationView.OnNavigationItemSelectedListener,
        NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    BottomNavigationView bottomNavigationView;
    ImageView profileImage;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    GoogleSignInClient googleSignInClient;
    private NetworkChangedListener networkChangedListener = new NetworkChangedListener();


    AppLockPreference appLockPreference;
    BiometricHelper biometricHelper;
    boolean isLockShowing = false;


    boolean doubleTap = false;

    NearbyFragment nearbyFragment = new NearbyFragment();
    EmergencyFragment emergencyFragment = new EmergencyFragment();
    HomeFragment homeFragment = new HomeFragment();
    ProfileFragment profileFragment = new ProfileFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        int theme = preferences.getInt("theme",
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        AppCompatDelegate.setDefaultNightMode(theme);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        ImageView ivAIAssistant = findViewById(R.id.ivAIAssistant);

        ivAIAssistant.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AIAssistantActivity.class);
            startActivity(intent);
        });

        appLockPreference = new AppLockPreference(this);
        biometricHelper = new BiometricHelper(this);


        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail().build();

        googleSignInClient = GoogleSignIn.getClient(this, gso);


        drawerLayout = findViewById(R.id.drawerlayout);
        navigationView = findViewById(R.id.navigationView);
        bottomNavigationView = findViewById(R.id.homeBottomNav);
        profileImage = findViewById(R.id.profilephoto);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null)
            getSupportActionBar().setDisplayShowTitleEnabled(false);

        profileImage.setOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));

        navigationView.setNavigationItemSelectedListener(this);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);

        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.menuBottomhome);
        }

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        boolean firstTime = preferences.getBoolean("isFirstTime", true);

        if (firstTime) {
            Welcome();
        }
    }

    private void Welcome() {

        AlertDialog.Builder ad = new AlertDialog.Builder(this);

        ad.setTitle("LIFE-LINK WELCOMES YOU");
        ad.setMessage("TODAY A DONOR TOMORROW A LEADER");

        ad.setPositiveButton("Thank You", (dialog, which) -> dialog.dismiss());

        ad.show();

        editor.putBoolean("isFirstTime", false);
        editor.apply();
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {

        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
            return;
        }

        if (doubleTap) {
            finishAffinity();
        } else {

            doubleTap = true;

            Toast.makeText(this,
                    "Press again to exit app",
                    Toast.LENGTH_SHORT).show();

            new Handler().postDelayed(() ->
                    doubleTap = false, 2000);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menulogout) {

            logout();

        } else if (id == R.id.myprofile) {
            startActivity(new Intent(this,MyProfileActivity.class));
            Toast.makeText(this,
                    "My Profile Opened",
                    Toast.LENGTH_SHORT).show();

        } else if (id == R.id.aboutus) {

            startActivity(new Intent(this,
                    AboutUsActivity.class));

        } else if (id == R.id.map) {

            startActivity(new Intent(this,
                    MyLocationActivity.class));

        } else if (id == R.id.settings) {

            startActivity(new Intent(this,
                    SettingActivity.class));
        } else if (id==R.id.menuLocalNotification) {
            startActivity(new Intent(this, NotificationActivity.class));

        }

        return true;
    }

    private void logout() {

        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Logout");
        ad.setMessage("Are you sure you want to logout?");
        ad.setPositiveButton("Cancel", (dialog, which) -> dialog.dismiss());
        ad.setNegativeButton("Logout", (dialog, which) -> {
            editor.clear().apply();

            FirebaseAuth.getInstance().signOut();

            googleSignInClient.signOut().addOnCompleteListener(task -> {

            });
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        ad.show();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.home) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, homeFragment)
                    .commit();

        } else if (id == R.id.settings) {

            startActivity(new Intent(this,
                    SettingActivity.class));

        } else if (id == R.id.about) {

            startActivity(new Intent(this,
                    AboutUsActivity.class));

        } else if (id == R.id.logout) {

            logout();

        } else if (id == R.id.menuBottomhome) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, homeFragment)
                    .commit();

        } else if (id == R.id.menuBottomNearby) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, nearbyFragment)
                    .commit();

        } else if (id == R.id.menuBottomemergency) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, emergencyFragment)
                    .commit();

        } else if (id == R.id.menuBottomprofile) {

            startActivity(new Intent(HomeActivity.this,
                    MyProfileActivity.class));

        }

        drawerLayout.closeDrawer(GravityCompat.START);

        return true;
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
    @Override
    protected void onStop() {
        super.onStop();

        if (appLockPreference.isAppLockEnabled()) {
            appLockPreference.setLockRequired(true);
        }
    }
}