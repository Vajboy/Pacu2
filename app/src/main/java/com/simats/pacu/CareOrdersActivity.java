package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityCareOrdersBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class CareOrdersActivity extends BaseActivity {

    private ActivityCareOrdersBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCareOrdersBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        patientName = getIntent().getStringExtra("name");

        binding.btnBack.setOnClickListener(v -> finish());
        
        // Make patient name clickable to navigate to Patient Details
        binding.tvName.setOnClickListener(v -> navigateToPatientDetails());
        
        // Setup tabs if needed, but for now it's a static UI matching the empty state
    }

    private void navigateToPatientDetails() {
        if (patientName != null) {
            Intent intent = new Intent(this, PatientDetailsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
        }
    }
}
