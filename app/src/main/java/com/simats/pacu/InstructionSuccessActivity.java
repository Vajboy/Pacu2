package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityInstructionSuccessBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class InstructionSuccessActivity extends BaseActivity {

    private ActivityInstructionSuccessBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInstructionSuccessBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvSuccessMessage.setText("Your care instruction for " + patientName + " has been sent to the nursing team.");
        }

        binding.btnBack.setOnClickListener(v -> finish());
        
        binding.btnViewAllInstructions.setOnClickListener(v -> {
            // Logic to view all instructions
            finish();
        });

        binding.btnIssueAnother.setOnClickListener(v -> {
            Intent intent = new Intent(this, IssueInstructionActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
            finish();
        });

        binding.btnBackToPatient.setOnClickListener(v -> {
            if (patientName != null) {
                Intent intent = new Intent(this, PatientDetailsActivity.class);
                intent.putExtra("name", patientName);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
            finish();
        });
    }
}
