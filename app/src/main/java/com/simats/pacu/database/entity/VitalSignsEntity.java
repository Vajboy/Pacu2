package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "vital_signs",
        foreignKeys = @ForeignKey(entity = PatientEntity.class,
                parentColumns = "id",
                childColumns = "patientId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("patientId")})
public class VitalSignsEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int patientId;
    private int heartRate;
    private int bpSystolic;
    private int bpDiastolic;
    private double spo2;
    private double temperature;
    private Date recordedAt;

    public VitalSignsEntity(int patientId, int heartRate, int bpSystolic, int bpDiastolic, double spo2, double temperature, Date recordedAt) {
        this.patientId = patientId;
        this.heartRate = heartRate;
        this.bpSystolic = bpSystolic;
        this.bpDiastolic = bpDiastolic;
        this.spo2 = spo2;
        this.temperature = temperature;
        this.recordedAt = recordedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) { this.heartRate = heartRate; }
    public int getBpSystolic() { return bpSystolic; }
    public void setBpSystolic(int bpSystolic) { this.bpSystolic = bpSystolic; }
    public int getBpDiastolic() { return bpDiastolic; }
    public void setBpDiastolic(int bpDiastolic) { this.bpDiastolic = bpDiastolic; }
    public double getSpo2() { return spo2; }
    public void setSpo2(double spo2) { this.spo2 = spo2; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public Date getRecordedAt() { return recordedAt; }
    public void setRecordedAt(Date recordedAt) { this.recordedAt = recordedAt; }
}