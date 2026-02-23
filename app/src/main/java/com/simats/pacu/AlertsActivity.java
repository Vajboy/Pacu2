package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityAlertsBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class AlertsActivity extends BaseActivity {

    private ActivityAlertsBinding binding;
    private int currentTab = 0; // 0 = Active, 1 = Acknowledged, 2 = Resolved

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAlertsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());

        setupTabListeners();

        setupBottomNavigation();
    }

    private void setupTabListeners() {
        binding.tabActive.setOnClickListener(v -> selectTab(0));
        binding.tabAcknowledged.setOnClickListener(v -> selectTab(1));
        binding.tabResolved.setOnClickListener(v -> selectTab(2));
    }

    private void selectTab(int tabIndex) {
        currentTab = tabIndex;
        updateTabUI();
    }

    private void updateTabUI() {
        // Reset all tabs
        binding.tabActive.setBackgroundResource(R.drawable.bg_tab_unselected);
        binding.tabActive.setTextColor(getColor(R.color.pacu_text_gray));
        binding.tabAcknowledged.setBackgroundResource(R.drawable.bg_tab_unselected);
        binding.tabAcknowledged.setTextColor(getColor(R.color.pacu_text_gray));
        binding.tabResolved.setBackgroundResource(R.drawable.bg_tab_unselected);
        binding.tabResolved.setTextColor(getColor(R.color.pacu_text_gray));

        // Update selected tab
        if (currentTab == 0) {
            binding.tabActive.setBackgroundResource(R.drawable.bg_tab_selected_blue);
            binding.tabActive.setTextColor(getColor(R.color.pacu_blue_primary));
            binding.tvEmptyText.setText("No active alerts");
        } else if (currentTab == 1) {
            binding.tabAcknowledged.setBackgroundResource(R.drawable.bg_tab_selected_blue);
            binding.tabAcknowledged.setTextColor(getColor(R.color.pacu_blue_primary));
            binding.tvEmptyText.setText("No acknowledged alerts");
        } else if (currentTab == 2) {
            binding.tabResolved.setBackgroundResource(R.drawable.bg_tab_selected_blue);
            binding.tabResolved.setTextColor(getColor(R.color.pacu_blue_primary));
            binding.tvEmptyText.setText("No resolved alerts");
        }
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
                return true;
            } else if (itemId == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });

        binding.bottomNavigation.setSelectedItemId(R.id.nav_alerts);
    }
}
