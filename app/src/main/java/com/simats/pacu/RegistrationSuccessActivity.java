package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import com.simats.pacu.databinding.ActivityRegistrationSuccessBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class RegistrationSuccessActivity extends BaseActivity {

    private ActivityRegistrationSuccessBinding binding;
    private String patientName;
    private String patientId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistrationSuccessBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        patientName = intent.getStringExtra("name");
        String age = intent.getStringExtra("age");
        String gender = intent.getStringExtra("gender");
        String procedure = intent.getStringExtra("procedure");
        String allergies = intent.getStringExtra("allergies");
        patientId = intent.getStringExtra("patientId");

        binding.tvSuccessMessage.setText(patientName + " has been successfully registered in the PACU system.");
        binding.tvPatientId.setText(patientId);
        binding.tvDetailName.setText(patientName);
        binding.tvDetailAge.setText(age + " years");
        binding.tvDetailGender.setText(gender);
        binding.tvDetailProcedure.setText(procedure);
        binding.tvDetailAllergies.setText(allergies);

        binding.btnBack.setOnClickListener(v -> finish());
        
        // Make patient name fields clickable to navigate to Patient Details
        binding.tvDetailName.setOnClickListener(v -> navigateToPatientDetails());
        binding.tvSuccessMessage.setOnClickListener(v -> navigateToPatientDetails());
        
        binding.btnEnterVitals.setOnClickListener(v -> {
            Intent vitalsIntent = new Intent(this, EnterVitalsActivity.class);
            vitalsIntent.putExtra("name", patientName);
            vitalsIntent.putExtra("patientId", patientId);
            startActivity(vitalsIntent);
        });

        binding.btnViewDetails.setOnClickListener(v -> navigateToPatientDetails());

        binding.tvRegisterAnother.setOnClickListener(v -> {
            Intent newRegistration = new Intent(this, RegisterPatientActivity.class);
            newRegistration.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(newRegistration);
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