package com.simats.pacu;

import android.os.Bundle;
import com.simats.pacu.databinding.ActivityPrivacySecurityBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class PrivacySecurityActivity extends BaseActivity {

    private ActivityPrivacySecurityBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPrivacySecurityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
    }
}
