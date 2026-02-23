package com.simats.pacu;

import android.os.Bundle;
import com.simats.pacu.databinding.ActivityAppSettingsBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class AppSettingsActivity extends BaseActivity {

    private ActivityAppSettingsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAppSettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
    }
}
