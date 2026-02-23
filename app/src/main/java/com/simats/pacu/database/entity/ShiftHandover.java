package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.ShiftStatus;
import java.util.Date;

@Entity(tableName = "shift_handovers",
        foreignKeys = {
                @ForeignKey(entity = User.class, parentColumns = "id", childColumns = "outgoingNurseId"),
                @ForeignKey(entity = User.class, parentColumns = "id", childColumns = "incomingNurseId"),
                @ForeignKey(entity = Patient.class, parentColumns = "id", childColumns = "patientId")
        },
        indices = {@Index("outgoingNurseId"), @Index("incomingNurseId"), @Index("patientId")})
public class ShiftHandover {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int outgoingNurseId;
    private int incomingNurseId;
    private int patientId;
    private String notes;
    private ShiftStatus status;
    private Date timestamp;

    public ShiftHandover(int outgoingNurseId, int incomingNurseId, int patientId, String notes, ShiftStatus status, Date timestamp) {
        this.outgoingNurseId = outgoingNurseId;
        this.incomingNurseId = incomingNurseId;
        this.patientId = patientId;
        this.notes = notes;
        this.status = status;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOutgoingNurseId() { return outgoingNurseId; }
    public void setOutgoingNurseId(int outgoingNurseId) { this.outgoingNurseId = outgoingNurseId; }

    public int getIncomingNurseId() { return incomingNurseId; }
    public void setIncomingNurseId(int incomingNurseId) { this.incomingNurseId = incomingNurseId; }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public ShiftStatus getStatus() { return status; }
    public void setStatus(ShiftStatus status) { this.status = status; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}