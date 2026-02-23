package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityNurseDashboardBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;

public class NurseDashboardActivity extends BaseActivity {

    private ActivityNurseDashboardBinding binding;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNurseDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sessionManager = new SessionManager(this);

        setupClickListeners();
        setupBottomNavigation();
    }

    private void setupClickListeners() {
        binding.cvRegisterPatient.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterPatientActivity.class);
            startActivity(intent);
        });

        binding.cvEnterVitals.setOnClickListener(v -> {
            Intent intent = new Intent(this, FindPatientActivity.class);
            startActivity(intent);
        });

        binding.cvViewInstructions.setOnClickListener(v -> {
            Intent intent = new Intent(this, AlertsActivity.class);
            startActivity(intent);
        });

        binding.cvShiftHandover.setOnClickListener(v -> {
            Intent intent = new Intent(this, ShiftHandoverActivity.class);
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
                Intent intent = new Intent(this, AlertsActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
        
        // Set Home as selected
        binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
    }
}
