package com.simats.pacu.network.models;

import com.google.gson.annotations.SerializedName;

public class VitalsResponse {
    @SerializedName("_id")
    private String id;
    private String patient; // Patient ID
    private String nurse; // Nurse ID
    private int heartRate;
    private int bloodPressureSystolic;
    private int bloodPressureDiastolic;
    private int oxygenLevel;
    private double temperature;
    private String recordedAt;

    public String getId() {
        return id;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public int getBloodPressureSystolic() {
        return bloodPressureSystolic;
    }

    public int getBloodPressureDiastolic() {
        return bloodPressureDiastolic;
    }

    public int getOxygenLevel() {
        return oxygenLevel;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getRecordedAt() {
        return recordedAt;
    }
}
