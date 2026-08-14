package com.example.blooddonornetwork;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.blooddonornetwork.databinding.ActivityMyLocationBinding;
import com.google.android.gms.maps.model.PolylineOptions;

public class MyLocationActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMyLocationBinding binding;


    private FusedLocationProviderClient fusedLocationProviderClient;
    private LocationCallback locationCallback;
    private Marker currentLocationMarker;
    private static final int LOCATIONPERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMyLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);


        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }


    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        binding.btnMapType.setOnClickListener(v ->

        { PopupMenu popupMenu = new PopupMenu(this, binding.btnMapType);
            popupMenu.getMenuInflater().inflate(R.menu.map_menu,popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.normal) {
                    mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
                } else if (id == R.id.satellite) {
                    mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
                } else if (id == R.id.hybrid) {
                    mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
                } else if (id == R.id.terrain) {
                    mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
                } else if (id == R.id.none) {
                    mMap.setMapType(GoogleMap.MAP_TYPE_NONE);
                }
                return true;
            });
            popupMenu.show();
        });
        // Add a marker in Sydney and move the camera
        LatLng office = new LatLng(20.944018729811265, 77.76924869760448);
        mMap.addMarker(new MarkerOptions()
                .position(office)
                .title("Marker in Office").icon(setIcon(MyLocationActivity.this, R.drawable.map)));

        mMap.moveCamera(CameraUpdateFactory.newLatLng(office));
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(office, 20), 4000, null);
        mMap.addCircle(new CircleOptions()
                .center(office)
                .radius(200)
                .strokeColor(Color.TRANSPARENT)
                .fillColor(Color.argb(70, 120, 50, 50)));


        LatLng college = new LatLng(20.94502922636427, 77.77269367890314);
        mMap.addMarker(new MarkerOptions()
                .position(college)
                .title("College")
                .icon(setIcon(MyLocationActivity.this, R.drawable.map)));

        mMap.moveCamera(CameraUpdateFactory.newLatLng(college));
        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(college, 20), 4000, null);
        mMap.addCircle(new CircleOptions()
                .center(college)
                .radius(200)
                .strokeColor(Color.TRANSPARENT)
                .fillColor(Color.argb(70, 120, 50, 50)));
        mMap.addPolyline(new PolylineOptions()
                .add(office, college)
                .color(Color.GREEN)
                .width(5));


        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATIONPERMISSION_CODE);
            return;
        }
        startLocationUpdates();
    }

    private void startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this,
                        Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        mMap.setMyLocationEnabled(true);
        LocationRequest locationRequest =
                new LocationRequest.Builder(
                        Priority.PRIORITY_HIGH_ACCURACY,
                        3000)
                        .setMinUpdateIntervalMillis(2000)
                        .build();
        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null)
                    return;
                android.location.Location location =
                        locationResult.getLastLocation();
                if (location == null)
                    return;
                LatLng currentLocation =
                        new LatLng(location.getLatitude(),
                                location.getLongitude());

                if (currentLocationMarker != null)
                    currentLocationMarker.remove();

                currentLocationMarker =
                        mMap.addMarker(new MarkerOptions()
                                .position(currentLocation)
                                .title("My Current Location"));

                mMap.animateCamera(
                        CameraUpdateFactory.newLatLngZoom(currentLocation, 17));
            }
        };
        fusedLocationProviderClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                getMainLooper());
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATIONPERMISSION_CODE) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationUpdates();
            }
        }
    }

    private BitmapDescriptor setIcon(MyLocationActivity myLocationActivity, int map) {
        Drawable drawable = ContextCompat.getDrawable(myLocationActivity, map);
        drawable.setBounds(0, 0,
                drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight());

        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bitmap);
        drawable.draw(canvas);

        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (locationCallback!=null)
        {
            fusedLocationProviderClient.removeLocationUpdates(locationCallback);
        }
    }
}