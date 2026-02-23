package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityShiftHandoverBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class ShiftHandoverActivity extends BaseActivity {

    private ActivityShiftHandoverBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityShiftHandoverBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        
        binding.btnCreateHandover.setOnClickListener(v -> {
            Intent intent = new Intent(this, HandoverSuccessActivity.class);
            startActivity(intent);
        });
    }
}
