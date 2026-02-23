package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityPatientDetailsBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class PatientDetailsActivity extends BaseActivity {

    private ActivityPatientDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPatientDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String name = getIntent().getStringExtra("name");
        if (name != null) {
            binding.tvPatientName.setText(name);
        }

        binding.btnBack.setOnClickListener(v -> finish());

        binding.btnViewOrders.setOnClickListener(v -> {
            Intent intent = new Intent(this, CareOrdersActivity.class);
            intent.putExtra("name", name);
            startActivity(intent);
        });

        binding.btnLiveMonitor.setOnClickListener(v -> {
            Intent intent = new Intent(this, LiveMonitorActivity.class);
            intent.putExtra("name", name);
            startActivity(intent);
        });

        binding.btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(this, PatientHistoryActivity.class);
            intent.putExtra("name", name);
            startActivity(intent);
        });
        
        binding.btnIssueNewInstruction.setOnClickListener(v -> {
            Intent intent = new Intent(this, IssueInstructionActivity.class);
            intent.putExtra("name", name);
            startActivity(intent);
        });
    }
}
