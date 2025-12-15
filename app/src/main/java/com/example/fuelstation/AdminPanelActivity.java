package com.example.fuelstation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminPanelActivity extends AppCompatActivity {

    ImageView imgProfile;
    Button btnLogout;

    // Stat TextViews
    TextView tvStations, tvActive, tvAlerts;

    // Menu Items
    LinearLayout menuManageStations, menuFuelUpdate, menuReports, menuNotifications, menuFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_panel);

        // Profile
        imgProfile = findViewById(R.id.imgProfile);

        // Stats
        tvStations = findViewById(R.id.tvStations);
        tvActive = findViewById(R.id.tvActive);
        tvAlerts = findViewById(R.id.tvAlerts);

        // Menu
        menuManageStations = findViewById(R.id.menuManageStations);
        menuFuelUpdate = findViewById(R.id.menuFuelUpdate);
        menuReports = findViewById(R.id.menuReports);
        menuNotifications = findViewById(R.id.menuNotifications);
        menuFeedback = findViewById(R.id.menuFeedback);

        // Logout
        btnLogout = findViewById(R.id.btnLogout);

        // Load dummy data (replace with API / Firebase)
        loadDashboardData();

        // Click listeners
        imgProfile.setOnClickListener(v ->
                Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
        );

        menuManageStations.setOnClickListener(v ->
                openScreen("Manage Fuel Stations")
        );

        menuFuelUpdate.setOnClickListener(v ->
                openScreen("Fuel Availability Update")
        );

        menuReports.setOnClickListener(v ->
                openScreen("Reports")
        );

        menuNotifications.setOnClickListener(v ->
                openScreen("Notifications")
        );

        menuFeedback.setOnClickListener(v ->
                openScreen("Feedback")
        );

        btnLogout.setOnClickListener(v -> logout());
    }

    private void loadDashboardData() {
        // Dummy values (replace later)
        tvStations.setText("12");
        tvActive.setText("10");
        tvAlerts.setText("2");
    }

    private void openScreen(String screenName) {
        Toast.makeText(this, screenName + " clicked", Toast.LENGTH_SHORT).show();

        // Example:
        // startActivity(new Intent(this, ManageStationsActivity.class));
    }

    private void logout() {
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();

        // Example:
        // startActivity(new Intent(this, LoginActivity.class));
        // finish();
    }
}