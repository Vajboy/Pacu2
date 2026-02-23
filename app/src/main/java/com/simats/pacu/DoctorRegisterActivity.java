package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.simats.pacu.databinding.ActivityDoctorRegisterBinding;
import com.simats.pacu.ui.common.BaseActivity;
import com.simats.pacu.utils.SessionManager;

public class DoctorRegisterActivity extends BaseActivity {

    private ActivityDoctorRegisterBinding binding;
    private SessionManager sessionManager;
    private String name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDoctorRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        sessionManager = new SessionManager(this);

        name = getIntent().getStringExtra("name");
        if (name != null) {
            binding.tvWelcome.setText("Hi, " + name + "!");
        }

        binding.btnCreateAccount.setOnClickListener(v -> registerDoctor());

        binding.btnSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void registerDoctor() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();
        
        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Frontend only: Simulating successful registration
        sessionManager.saveSession(
                "demo_token",
                "demo_id",
                name != null ? name : "Doctor",
                email,
                "Doctor"
        );

        Toast.makeText(DoctorRegisterActivity.this, "Account Created Successfully (Demo)", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(DoctorRegisterActivity.this, DoctorDashboardActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
