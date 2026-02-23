package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.AlertType;
import java.util.Date;

@Entity(tableName = "alerts",
        foreignKeys = @ForeignKey(entity = Patient.class,
                parentColumns = "id",
                childColumns = "patientId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("patientId")})
public class Alert {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int patientId;
    private String message;
    private AlertType type;
    private Date timestamp;
    private boolean isResolved;

    public Alert(int patientId, String message, AlertType type, Date timestamp, boolean isResolved) {
        this.patientId = patientId;
        this.message = message;
        this.type = type;
        this.timestamp = timestamp;
        this.isResolved = isResolved;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public AlertType getType() { return type; }
    public void setType(AlertType type) { this.type = type; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public boolean isResolved() { return isResolved; }
    public void setResolved(boolean resolved) { isResolved = resolved; }
}