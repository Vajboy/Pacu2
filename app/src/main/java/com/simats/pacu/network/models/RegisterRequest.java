package com.simats.pacu.network.models;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String role; // "Nurse", "Doctor", "Admin"

    public RegisterRequest(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
