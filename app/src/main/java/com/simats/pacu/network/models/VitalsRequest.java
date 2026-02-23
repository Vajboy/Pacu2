package com.simats.pacu.network.models;

import com.google.gson.annotations.SerializedName;

public class VitalsRequest {
    @SerializedName("patient")
    private String patientId; // Expecting ID
    
    @SerializedName("heart_rate")
    private int heartRate;
    
    @SerializedName("bp_systolic")
    private int bloodPressureSystolic;
    
    @SerializedName("bp_diastolic")
    private int bloodPressureDiastolic;
    
    @SerializedName("spo2")
    private int oxygenLevel;

    @SerializedName("resp_rate")
    private int respRate;
    
    @SerializedName("temperature")
    private double temperature;
    
    @SerializedName("consciousness")
    private String consciousness;

    public VitalsRequest(String patientId, int heartRate, int bloodPressureSystolic, int bloodPressureDiastolic, int oxygenLevel, int respRate, double temperature, String consciousness) {
        this.patientId = patientId;
        this.heartRate = heartRate;
        this.bloodPressureSystolic = bloodPressureSystolic;
        this.bloodPressureDiastolic = bloodPressureDiastolic;
        this.oxygenLevel = oxygenLevel;
        this.respRate = respRate;
        this.temperature = temperature;
        this.consciousness = consciousness;
    }
}
