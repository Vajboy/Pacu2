package com.simats.pacu.network.models;

public class PatientRequest {
    @com.google.gson.annotations.SerializedName("full_name")
    private String name;
    private int age;
    private String gender;
    @com.google.gson.annotations.SerializedName("surgery_type")
    private String surgeryType;
    @com.google.gson.annotations.SerializedName("bed_number")
    private String bedNumber;

    public PatientRequest(String name, int age, String gender, String surgeryType, String bedNumber) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.surgeryType = surgeryType;
        this.bedNumber = bedNumber;
    }
}
