package com.simats.pacu.model;

public class VitalsRequest {
    public String recordedAt;
    public Integer systolicBP;
    public Integer diastolicBP;
    public Integer heartRate;
    public Integer spo2;
    public Integer respRate;
    public Double temperature;
    public Integer painScore;
    public String remarks;

    public VitalsRequest(String recordedAt, Integer systolicBP, Integer diastolicBP,
                         Integer heartRate, Integer spo2, Integer respRate,
                         Double temperature, Integer painScore, String remarks) {
        this.recordedAt = recordedAt;
        this.systolicBP = systolicBP;
        this.diastolicBP = diastolicBP;
        this.heartRate = heartRate;
        this.spo2 = spo2;
        this.respRate = respRate;
        this.temperature = temperature;
        this.painScore = painScore;
        this.remarks = remarks;
    }
}
