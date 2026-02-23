package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.simats.pacu.databinding.ActivitySelectRoleBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;
import com.google.android.material.card.MaterialCardView;

public class SelectRoleActivity extends BaseActivity {

    private ActivitySelectRoleBinding binding;
    private SessionManager sessionManager;
    private String selectedRole = "Nurse"; // Default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySelectRoleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sessionManager = new SessionManager(this);

        updateRoleUI();

        binding.cvNurse.setOnClickListener(v -> {
            selectedRole = "Nurse";
            updateRoleUI();
        });

        binding.cvDoctor.setOnClickListener(v -> {
            selectedRole = "Doctor";
            updateRoleUI();
        });

        binding.btnSignIn.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedRole.equals("Doctor")) {
                Intent intent = new Intent(this, DoctorRegisterActivity.class);
                intent.putExtra("name", name);
                startActivity(intent);
            } else {
                sessionManager.setLogin(true);
                sessionManager.setRole(selectedRole);
                navigateToDashboard(selectedRole);
            }
        });
    }

    private void updateRoleUI() {
        MaterialCardView cvNurse = (MaterialCardView) binding.cvNurse;
        MaterialCardView cvDoctor = (MaterialCardView) binding.cvDoctor;

        if (selectedRole.equals("Nurse")) {
            cvNurse.setCardElevation(dpToPx(8));
            cvNurse.setStrokeWidth(4);
            cvNurse.setStrokeColor(getResources().getColor(R.color.pacu_blue_primary));
            
            cvDoctor.setCardElevation(dpToPx(2));
            cvDoctor.setStrokeWidth(0);
            
            binding.etName.setHint("Nurse Anna");
        } else {
            cvDoctor.setCardElevation(dpToPx(8));
            cvDoctor.setStrokeWidth(4);
            cvDoctor.setStrokeColor(getResources().getColor(R.color.pacu_blue_primary));
            
            cvNurse.setCardElevation(dpToPx(2));
            cvNurse.setStrokeWidth(0);
            
            binding.etName.setHint("Dr. Barath");
        }
    }
    
    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private void navigateToDashboard(String role) {
        Intent intent;
        if (role.equals("Doctor")) {
            intent = new Intent(this, DoctorDashboardActivity.class);
        } else {
            intent = new Intent(this, NurseDashboardActivity.class);
        }
        startActivity(intent);
        finish();
    }
}
