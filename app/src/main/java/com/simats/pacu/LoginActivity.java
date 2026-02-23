package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.simats.pacu.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            binding.btnLogin.setEnabled(false);
            binding.btnLogin.setText("Logging in...");

            com.simats.pacu.network.ApiService apiService = com.simats.pacu.network.RetrofitClient.getInstance(this).create(com.simats.pacu.network.ApiService.class);
            com.simats.pacu.network.models.LoginRequest loginRequest = new com.simats.pacu.network.models.LoginRequest(email, password);

            apiService.login(loginRequest).enqueue(new retrofit2.Callback<com.simats.pacu.network.models.LoginResponse>() {
                @Override
                public void onResponse(retrofit2.Call<com.simats.pacu.network.models.LoginResponse> call, retrofit2.Response<com.simats.pacu.network.models.LoginResponse> response) {
                    binding.btnLogin.setEnabled(true);
                    binding.btnLogin.setText("Login");

                    if (response.isSuccessful() && response.body() != null) {
                        com.simats.pacu.network.models.LoginResponse loginResponse = response.body();
                        // Save session
                        com.simats.pacu.utils.SessionManager sessionManager = new com.simats.pacu.utils.SessionManager(LoginActivity.this);
                        sessionManager.saveSession(
                                loginResponse.getToken(),
                                loginResponse.getId(),
                                loginResponse.getName(),
                                loginResponse.getEmail(),
                                loginResponse.getRole()
                        );

                        Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        
                        // Navigate based on role
                        String role = loginResponse.getRole();
                        Intent intent;
                        if ("DOCTOR".equalsIgnoreCase(role)) {
                             intent = new Intent(LoginActivity.this, DoctorDashboardActivity.class);
                        } else {
                             intent = new Intent(LoginActivity.this, NurseDashboardActivity.class);
                        }
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, "Login Failed: " + response.message(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(retrofit2.Call<com.simats.pacu.network.models.LoginResponse> call, Throwable t) {
                    binding.btnLogin.setEnabled(true);
                    binding.btnLogin.setText("Login");
                    Toast.makeText(LoginActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });

        binding.tvForgotPassword.setOnClickListener(v -> {
             // Placeholder for forgot password
             Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show();
        });
        
        binding.tvCreateAccount.setOnClickListener(v -> {
             Toast.makeText(this, "Redirecting to registration...", Toast.LENGTH_SHORT).show();
             startActivity(new Intent(this, DoctorRegisterActivity.class));
        });
    }
}
