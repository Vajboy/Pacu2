package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityHandoverSuccessBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class HandoverSuccessActivity extends BaseActivity {

    private ActivityHandoverSuccessBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHandoverSuccessBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        
        binding.btnReturnDashboard.setOnClickListener(v -> {
            Intent intent = new Intent(this, NurseDashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
