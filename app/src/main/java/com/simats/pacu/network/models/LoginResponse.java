package com.simats.pacu.network.models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("access")
    public String token;
    
    @SerializedName("refresh")
    public String refreshToken;
    
    public User user;
    public String message;

    public static class User {
        public String id; // Django ID
        public String username;
        public String email;
        public String role;
        @SerializedName("first_name")
        public String firstName;
        @SerializedName("last_name")
        public String lastName;
    }
    
    // Getters
    public String getToken() { return token; }
    public String getRefreshToken() { return refreshToken; }
    public String getId() { return user != null ? user.id : null; }
    public String getName() { 
        if (user == null) return null;
        if (user.username != null) return user.username;
        return user.firstName + " " + user.lastName;
    }
    public String getEmail() { return user != null ? user.email : null; }
    public String getRole() { return user != null ? user.role : null; }
}
