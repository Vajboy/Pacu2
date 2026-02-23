package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityFindPatientBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class FindPatientActivity extends BaseActivity {

    private ActivityFindPatientBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFindPatientBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupClickListeners();
        setupBottomNavigation();
    }

    private void setupClickListeners() {
        binding.btnBack.setOnClickListener(v -> finish());

        // Make entire patient cards clickable
        binding.patientCardMaria.setOnClickListener(v -> {
            navigateToPatientDetails("Maria Santos");
        });

        binding.patientCardJames.setOnClickListener(v -> {
            navigateToPatientDetails("James Wilson");
        });

        binding.patientCardEmily.setOnClickListener(v -> {
            navigateToPatientDetails("Emily Chen");
        });
        
        // Make individual patient name TextViews directly clickable (especially for Doctor role)
        binding.tvNameMaria.setOnClickListener(v -> {
            navigateToPatientDetails("Maria Santos");
        });

        binding.tvNameJames.setOnClickListener(v -> {
            navigateToPatientDetails("James Wilson");
        });

        binding.tvNameEmily.setOnClickListener(v -> {
            navigateToPatientDetails("Emily Chen");
        });

        binding.btnSearch.setOnClickListener(v -> {
            String query = binding.etSearch.getText().toString().trim();
            if (!query.isEmpty()) {
                showToast("Searching for: " + query);
            }
        });
    }

    private void navigateToPatientDetails(String patientName) {
        Intent intent = new Intent(this, PatientDetailsActivity.class);
        intent.putExtra("name", patientName);
        startActivity(intent);
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_patients);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                Intent intent = new Intent(this, DoctorDashboardActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_patients) {
                return true;
            } else if (itemId == R.id.nav_alerts) {
                // Navigate to Alerts if exists
                return true;
            } else if (itemId == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });
    }
}
