package com.simats.pacu.network.models;

public class PatientResponse {
    public int id;
    
    @com.google.gson.annotations.SerializedName("full_name")
    public String fullName;
    
    public int age;
    public String gender;
    
    @com.google.gson.annotations.SerializedName("surgery_type")
    public String surgeryType;
    
    @com.google.gson.annotations.SerializedName("bed_number")
    public String bedNumber;
    
    public String status;
    
    public int getId() { return id; }
    public String getFullName() { return fullName; }
}
