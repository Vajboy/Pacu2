package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import com.simats.pacu.databinding.ActivityRegisterPatientBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;

public class RegisterPatientActivity extends BaseActivity {

    private ActivityRegisterPatientBinding binding;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterPatientBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        sessionManager = new SessionManager(this);

        setupSpinners();

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnRegister.setOnClickListener(v -> registerPatient());
    }

    private void setupSpinners() {
        String[] genders = {"Select Gender", "Male", "Female", "Other"};
        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, genders);
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerGender.setAdapter(genderAdapter);

        String[] surgeries = {"Select Surgery Type", "Laparoscopic Cholecystectomy", "Total Knee Replacement", "Appendectomy", "Cardiac Catheterization"};
        ArrayAdapter<String> surgeryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, surgeries);
        surgeryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerSurgeryType.setAdapter(surgeryAdapter);
    }

    private void registerPatient() {
        String name = binding.etFullName.getText().toString().trim();
        String ageStr = binding.etAge.getText().toString().trim();
        String gender = binding.spinnerGender.getSelectedItem().toString();
        String procedure = binding.spinnerSurgeryType.getSelectedItem().toString();

        if (name.isEmpty() || ageStr.isEmpty() || gender.equals("Select Gender") || procedure.equals("Select Surgery Type")) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create Request
        com.simats.pacu.network.models.PatientRequest request = new com.simats.pacu.network.models.PatientRequest(
                name, 
                Integer.parseInt(ageStr), 
                gender, 
                procedure,
                "" // Bed number optional/not in UI yet
        );
        
        binding.btnRegister.setEnabled(false);
        binding.btnRegister.setText("Registering...");

        com.simats.pacu.network.RetrofitClient.getInstance(this)
                .create(com.simats.pacu.network.ApiService.class)
                .createPatient(request)
                .enqueue(new retrofit2.Callback<com.simats.pacu.network.models.PatientResponse>() {
                    @Override
                    public void onResponse(retrofit2.Call<com.simats.pacu.network.models.PatientResponse> call, retrofit2.Response<com.simats.pacu.network.models.PatientResponse> response) {
                        binding.btnRegister.setEnabled(true);
                        binding.btnRegister.setText("Register Patient");

                        if (response.isSuccessful() && response.body() != null) {
                            com.simats.pacu.network.models.PatientResponse patient = response.body();
                            Toast.makeText(RegisterPatientActivity.this, "Patient Registered Successfully", Toast.LENGTH_SHORT).show();
                            
                            Intent intent = new Intent(RegisterPatientActivity.this, RegistrationSuccessActivity.class);
                            intent.putExtra("name", patient.getFullName());
                            intent.putExtra("patientId", String.valueOf(patient.getId()));
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(RegisterPatientActivity.this, "Registration Failed: " + response.message(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(retrofit2.Call<com.simats.pacu.network.models.PatientResponse> call, Throwable t) {
                        binding.btnRegister.setEnabled(true);
                        binding.btnRegister.setText("Register Patient");
                        Toast.makeText(RegisterPatientActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
