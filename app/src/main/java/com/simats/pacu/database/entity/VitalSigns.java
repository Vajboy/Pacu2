package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "vital_signs",
        foreignKeys = @ForeignKey(entity = Patient.class,
                parentColumns = "id",
                childColumns = "patientId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("patientId")})
public class VitalSigns {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int patientId;
    private double heartRate;
    private double bloodPressureSystolic;
    private double bloodPressureDiastolic;
    private double oxygenSaturation;
    private double temperature;
    private double respiratoryRate;
    private Date timestamp;

    public VitalSigns(int patientId, double heartRate, double bloodPressureSystolic, double bloodPressureDiastolic, double oxygenSaturation, double temperature, double respiratoryRate, Date timestamp) {
        this.patientId = patientId;
        this.heartRate = heartRate;
        this.bloodPressureSystolic = bloodPressureSystolic;
        this.bloodPressureDiastolic = bloodPressureDiastolic;
        this.oxygenSaturation = oxygenSaturation;
        this.temperature = temperature;
        this.respiratoryRate = respiratoryRate;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public double getHeartRate() { return heartRate; }
    public void setHeartRate(double heartRate) { this.heartRate = heartRate; }

    public double getBloodPressureSystolic() { return bloodPressureSystolic; }
    public void setBloodPressureSystolic(double bloodPressureSystolic) { this.bloodPressureSystolic = bloodPressureSystolic; }

    public double getBloodPressureDiastolic() { return bloodPressureDiastolic; }
    public void setBloodPressureDiastolic(double bloodPressureDiastolic) { this.bloodPressureDiastolic = bloodPressureDiastolic; }

    public double getOxygenSaturation() { return oxygenSaturation; }
    public void setOxygenSaturation(double oxygenSaturation) { this.oxygenSaturation = oxygenSaturation; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getRespiratoryRate() { return respiratoryRate; }
    public void setRespiratoryRate(double respiratoryRate) { this.respiratoryRate = respiratoryRate; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}