package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityPatientHistoryBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class PatientHistoryActivity extends BaseActivity {

    private ActivityPatientHistoryBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPatientHistoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
        
        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvPatientName.setText(patientName);
            binding.tvNameTitle.setText(patientName);
        }
        
        // Make patient name clickable to navigate to Patient Details
        binding.tvPatientName.setOnClickListener(v -> navigateToPatientDetails());
        binding.tvNameTitle.setOnClickListener(v -> navigateToPatientDetails());
        
        // Setup category tab click listeners
        binding.tabAllEvents.setOnClickListener(v -> navigateToAllEvents());
        binding.tabVitals.setOnClickListener(v -> navigateToVitals());
        binding.tabInstructions.setOnClickListener(v -> navigateToInstructions());
        binding.tabAlerts.setOnClickListener(v -> navigateToAlerts());
    }

    private void navigateToPatientDetails() {
        if (patientName != null) {
            Intent intent = new Intent(this, PatientDetailsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }

    private void navigateToAllEvents() {
        // Navigate to all events or keep on current page
        // For now, just show a toast or keep it on history view
    }

    private void navigateToVitals() {
        if (patientName != null) {
            Intent intent = new Intent(this, EnterVitalsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }

    private void navigateToInstructions() {
        if (patientName != null) {
            Intent intent = new Intent(this, CareOrdersActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }

    private void navigateToAlerts() {
        Intent intent = new Intent(this, AlertsActivity.class);
        startActivity(intent);
    }
}
