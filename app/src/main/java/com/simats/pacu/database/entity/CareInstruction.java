package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "care_instructions",
        foreignKeys = @ForeignKey(entity = Patient.class,
                parentColumns = "id",
                childColumns = "patientId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("patientId")})
public class CareInstruction {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int patientId;
    private String instruction;
    private String doctorName;
    private Date createdAt;
    private boolean isCompleted;

    public CareInstruction(int patientId, String instruction, String doctorName, Date createdAt, boolean isCompleted) {
        this.patientId = patientId;
        this.instruction = instruction;
        this.doctorName = doctorName;
        this.createdAt = createdAt;
        this.isCompleted = isCompleted;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getInstruction() { return instruction; }
    public void setInstruction(String instruction) { this.instruction = instruction; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}