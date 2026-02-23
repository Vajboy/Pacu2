package com.simats.pacu.model;

import java.util.Date;

public class VitalSigns {
    private String id;
    private String patientId;
    private Date timestamp;
    private int heartRate;
    private int bloodPressureSystolic;
    private int bloodPressureDiastolic;
    private double spO2;
    private double temperature;
    private double respiratoryRate;
    private int painScore;
    private int recoveryScore;
    private String recordedByUserId;

    public VitalSigns() {}

    public VitalSigns(String id, String patientId, Date timestamp, int heartRate, int bloodPressureSystolic, int bloodPressureDiastolic, double spO2, double temperature, double respiratoryRate, int painScore, int recoveryScore, String recordedByUserId) {
        this.id = id;
        this.patientId = patientId;
        this.timestamp = timestamp;
        this.heartRate = heartRate;
        this.bloodPressureSystolic = bloodPressureSystolic;
        this.bloodPressureDiastolic = bloodPressureDiastolic;
        this.spO2 = spO2;
        this.temperature = temperature;
        this.respiratoryRate = respiratoryRate;
        this.painScore = painScore;
        this.recoveryScore = recoveryScore;
        this.recordedByUserId = recordedByUserId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) { this.heartRate = heartRate; }

    public int getBloodPressureSystolic() { return bloodPressureSystolic; }
    public void setBloodPressureSystolic(int bloodPressureSystolic) { this.bloodPressureSystolic = bloodPressureSystolic; }

    public int getBloodPressureDiastolic() { return bloodPressureDiastolic; }
    public void setBloodPressureDiastolic(int bloodPressureDiastolic) { this.bloodPressureDiastolic = bloodPressureDiastolic; }

    public double getSpO2() { return spO2; }
    public void setSpO2(double spO2) { this.spO2 = spO2; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getRespiratoryRate() { return respiratoryRate; }
    public void setRespiratoryRate(double respiratoryRate) { this.respiratoryRate = respiratoryRate; }

    public int getPainScore() { return painScore; }
    public void setPainScore(int painScore) { this.painScore = painScore; }

    public int getRecoveryScore() { return recoveryScore; }
    public void setRecoveryScore(int recoveryScore) { this.recoveryScore = recoveryScore; }

    public String getRecordedByUserId() { return recordedByUserId; }
    public void setRecordedByUserId(String recordedByUserId) { this.recordedByUserId = recordedByUserId; }

    @Override
    public String toString() {
        return "VitalSigns{" +
                "id='" + id + '\'' +
                ", patientId='" + patientId + '\'' +
                ", timestamp=" + timestamp +
                ", heartRate=" + heartRate +
                ", bloodPressureSystolic=" + bloodPressureSystolic +
                ", bloodPressureDiastolic=" + bloodPressureDiastolic +
                ", spO2=" + spO2 +
                ", temperature=" + temperature +
                ", respiratoryRate=" + respiratoryRate +
                ", painScore=" + painScore +
                ", recoveryScore=" + recoveryScore +
                ", recordedByUserId='" + recordedByUserId + '\'' +
                '}';
    }
}