package com.simats.pacu.model;

public class LoginResponse {
    public String token;
    public User user;

    public static class User {
        public String id;
        public String name;
        public String email;
        public String role;
    }
}
