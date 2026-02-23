package com.simats.pacu;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.simats.pacu.databinding.ActivityHelpSupportBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class HelpSupportActivity extends BaseActivity {

    private ActivityHelpSupportBinding binding;
    private int currentTab = 0; // 0=Help Center, 1=FAQ, 2=Language, 3=About

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHelpSupportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        setupTabListeners();
        selectTab(0); // Set default tab
    }

    private void setupTabListeners() {
        binding.tabHelpCenter.setOnClickListener(v -> selectTab(0));
        binding.tabFaq.setOnClickListener(v -> selectTab(1));
        binding.tabLanguage.setOnClickListener(v -> selectTab(2));
        binding.tabAbout.setOnClickListener(v -> selectTab(3));
    }

    private void selectTab(int tabIndex) {
        currentTab = tabIndex;
        updateTabUI();
    }

    private void updateTabUI() {
        // Reset all tabs
        binding.tabHelpCenter.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_unselected));
        binding.tabHelpCenter.setTextColor(ContextCompat.getColor(this, R.color.pacu_text_gray));

        binding.tabFaq.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_unselected));
        binding.tabFaq.setTextColor(ContextCompat.getColor(this, R.color.pacu_text_gray));

        binding.tabLanguage.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_unselected));
        binding.tabLanguage.setTextColor(ContextCompat.getColor(this, R.color.pacu_text_gray));

        binding.tabAbout.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_unselected));
        binding.tabAbout.setTextColor(ContextCompat.getColor(this, R.color.pacu_text_gray));

        // Hide all content
        binding.contentHelpCenter.setVisibility(android.view.View.GONE);
        binding.contentFaq.setVisibility(android.view.View.GONE);
        binding.contentLanguage.setVisibility(android.view.View.GONE);
        binding.contentAbout.setVisibility(android.view.View.GONE);

        // Select current tab
        if (currentTab == 0) {
            binding.tabHelpCenter.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_selected_blue));
            binding.tabHelpCenter.setTextColor(ContextCompat.getColor(this, R.color.pacu_blue_primary));
            binding.contentHelpCenter.setVisibility(android.view.View.VISIBLE);
        } else if (currentTab == 1) {
            binding.tabFaq.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_selected_blue));
            binding.tabFaq.setTextColor(ContextCompat.getColor(this, R.color.pacu_blue_primary));
            binding.contentFaq.setVisibility(android.view.View.VISIBLE);
        } else if (currentTab == 2) {
            binding.tabLanguage.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_selected_blue));
            binding.tabLanguage.setTextColor(ContextCompat.getColor(this, R.color.pacu_blue_primary));
            binding.contentLanguage.setVisibility(android.view.View.VISIBLE);
        } else if (currentTab == 3) {
            binding.tabAbout.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_selected_blue));
            binding.tabAbout.setTextColor(ContextCompat.getColor(this, R.color.pacu_blue_primary));
            binding.contentAbout.setVisibility(android.view.View.VISIBLE);
        }
    }
}
