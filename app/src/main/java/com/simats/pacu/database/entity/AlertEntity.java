package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.AlertType;
import java.util.Date;

@Entity(tableName = "alerts",
        foreignKeys = @ForeignKey(entity = PatientEntity.class,
                parentColumns = "id",
                childColumns = "patientId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("patientId")})
public class AlertEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int patientId;
    private String message;
    private AlertType severity;
    private Date createdAt;

    public AlertEntity(int patientId, String message, AlertType severity, Date createdAt) {
        this.patientId = patientId;
        this.message = message;
        this.severity = severity;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public AlertType getSeverity() { return severity; }
    public void setSeverity(AlertType severity) { this.severity = severity; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}