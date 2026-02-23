package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityInstructionSentBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class InstructionSentActivity extends BaseActivity {

    private ActivityInstructionSentBinding binding;
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInstructionSentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvInstructionText.setText("Your care instruction for " + patientName + " has been sent to the nursing team.");
        }

        binding.btnBack.setOnClickListener(v -> finish());

        // View All Instructions button
        binding.btnViewAllInstructions.setOnClickListener(v -> {
            showToast("View All Instructions clicked");
        });

        // Issue Another Instruction button
        binding.btnIssueAnotherInstruction.setOnClickListener(v -> {
            Intent intent = new Intent(this, IssueInstructionActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
            finish();
        });

        // Back to Patient button
        binding.btnBackToPatient.setOnClickListener(v -> {
            Intent intent = new Intent(this, PatientDetailsActivity.class);
            intent.putExtra("name", patientName);
            startActivity(intent);
            finish();
        });
    }
}
