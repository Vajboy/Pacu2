package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityVitalsSuccessBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class VitalsSuccessActivity extends BaseActivity {

    private ActivityVitalsSuccessBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityVitalsSuccessBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvSuccessMessage.setText("Vital signs for " + patientName + " have been recorded successfully.");
        }

        binding.btnBack.setOnClickListener(v -> finish());
        
        // Make success message text clickable to navigate to Patient Details
        binding.tvSuccessMessage.setOnClickListener(v -> navigateToPatientDetails());
        
        binding.btnViewPatient.setOnClickListener(v -> navigateToPatientDetails());

        binding.btnRecordNew.setOnClickListener(v -> {
            finish(); // Go back to EnterVitalsActivity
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
