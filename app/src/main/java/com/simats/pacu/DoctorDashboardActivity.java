package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityDoctorDashboardBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;

public class DoctorDashboardActivity extends BaseActivity {

    private ActivityDoctorDashboardBinding binding;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDoctorDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sessionManager = new SessionManager(this);

        setupClickListeners();
        setupBottomNavigation();
    }

    private void setupClickListeners() {
        binding.cvFindPatient.setOnClickListener(v -> {
            Intent intent = new Intent(this, FindPatientActivity.class);
            startActivity(intent);
        });

        binding.cvViewAlerts.setOnClickListener(v -> {
            // Placeholder for Alerts
            showToast("View Alerts clicked");
        });

        binding.cvIssueInstructions.setOnClickListener(v -> {
            Intent intent = new Intent(this, FindPatientActivity.class);
            startActivity(intent);
        });
        
        // Navigate to Alerts when notification bell is clicked
        binding.btnNotifications.setOnClickListener(v -> {
            Intent intent = new Intent(this, AlertsActivity.class);
            startActivity(intent);
        });
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_patients) {
                Intent intent = new Intent(this, FindPatientActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_alerts) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
        
        binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
    }
}
