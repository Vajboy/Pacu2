package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityProfileBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;

public class ProfileActivity extends BaseActivity {

    private ActivityProfileBinding binding;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());

        sessionManager = new SessionManager(this);

        // Menu item click listeners
        binding.menuNotifications.setOnClickListener(v -> {
            Intent intent = new Intent(this, AlertsActivity.class);
            startActivity(intent);
        });

        binding.menuAppSettings.setOnClickListener(v -> {
            Intent intent = new Intent(this, AppSettingsActivity.class);
            startActivity(intent);
        });

        binding.menuPrivacySecurity.setOnClickListener(v -> {
            Intent intent = new Intent(this, PrivacySecurityActivity.class);
            startActivity(intent);
        });

        binding.menuHelpSupport.setOnClickListener(v -> {
            Intent intent = new Intent(this, HelpSupportActivity.class);
            startActivity(intent);
        });

        binding.btnLogout.setOnClickListener(v -> {
            // Clear session and go to login
            sessionManager.logoutUser();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                Intent intent = new Intent(this, NurseDashboardActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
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
                return true;
            }
            return false;
        });
        
        binding.bottomNavigation.setSelectedItemId(R.id.nav_profile);
    }
}
