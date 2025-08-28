package com.example.courier;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class RiderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.rider_activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.riderbottom_navigation);
        Button logoutButton = findViewById(R.id.logout_button);

        // Load the default fragment (Pickup)
        loadFragment(new PickupFragment());

        // Set up item selection listener for Bottom Navigation
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;

                if (item.getItemId() == R.id.nav_pickup) {
                    selectedFragment = new PickupFragment();
                } else if (item.getItemId() == R.id.nav_statusUpdate) {
                    selectedFragment = new StatusUpdateFragment();
                }

                if (selectedFragment != null) {
                    loadFragment(selectedFragment);
                }
                return true;
            }
        });

        // Logout Button Logic
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Check internet connection before logout
                if (isInternetAvailable()) {
                    // Clear SharedPreferences
                    SharedPreferences sharedPreferences = getSharedPreferences("CourierAppPrefs", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.clear(); // Clear all saved data
                    editor.apply();

                    // Redirect to LoginActivity
                    Intent intent = new Intent(RiderActivity.this, LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Prevent going back to RiderActivity
                    startActivity(intent);
                    finish(); // Close RiderActivity
                } else {
                    // Internet not available, show message
                    Toast.makeText(RiderActivity.this, "Logout failed. No internet connection.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Method to load fragments
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .commit();
    }

    // Method to check if the internet is available
    private boolean isInternetAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            return networkInfo != null && networkInfo.isConnected();
        }
        return false;
    }
}
