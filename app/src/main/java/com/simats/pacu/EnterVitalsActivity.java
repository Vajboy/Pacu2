package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityEnterVitalsBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class EnterVitalsActivity extends BaseActivity {

    private ActivityEnterVitalsBinding binding;
    private String patientName;
    private String patientId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEnterVitalsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        patientName = intent.getStringExtra("name");
        patientId = intent.getStringExtra("patientId");

        if (patientName != null && patientId != null) {
            binding.tvPatientInfoHeader.setText(patientName + " • " + patientId);
        }

        binding.btnBack.setOnClickListener(v -> finish());
        
        // Make patient info header clickable to navigate to Patient Details
        binding.tvPatientInfoHeader.setOnClickListener(v -> navigateToPatientDetails());
        
        binding.btnSaveVitals.setOnClickListener(v -> {
            Intent successIntent = new Intent(this, VitalsSuccessActivity.class);
            successIntent.putExtra("name", patientName);
            startActivity(successIntent);
            finish();
        });
    }

    private void navigateToPatientDetails() {
        if (patientName != null) {
            Intent intent = new Intent(this, PatientDetailsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }
}