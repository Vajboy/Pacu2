package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityLiveMonitorBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class LiveMonitorActivity extends BaseActivity {

    private ActivityLiveMonitorBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLiveMonitorBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        
        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvName.setText(patientName);
        }
        
        // Make patient name clickable to navigate to Patient Details
        binding.tvName.setOnClickListener(v -> navigateToPatientDetails());
    }

    private void navigateToPatientDetails() {
        if (patientName != null) {
            Intent intent = new Intent(this, PatientDetailsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }
}
