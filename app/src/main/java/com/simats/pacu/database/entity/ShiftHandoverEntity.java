package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "shift_handovers",
        foreignKeys = {
                @ForeignKey(entity = UserEntity.class,
                        parentColumns = "id",
                        childColumns = "fromUserId"),
                @ForeignKey(entity = UserEntity.class,
                        parentColumns = "id",
                        childColumns = "toUserId"),
                @ForeignKey(entity = PatientEntity.class,
                        parentColumns = "id",
                        childColumns = "patientId")
        },
        indices = {@Index("fromUserId"), @Index("toUserId"), @Index("patientId")})
public class ShiftHandoverEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int fromUserId;
    private int toUserId;
    private int patientId;
    private String notes;
    private Date handoverTime;

    public ShiftHandoverEntity(int fromUserId, int toUserId, int patientId, String notes, Date handoverTime) {
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.patientId = patientId;
        this.notes = notes;
        this.handoverTime = handoverTime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getFromUserId() { return fromUserId; }
    public void setFromUserId(int fromUserId) { this.fromUserId = fromUserId; }
    public int getToUserId() { return toUserId; }
    public void setToUserId(int toUserId) { this.toUserId = toUserId; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Date getHandoverTime() { return handoverTime; }
    public void setHandoverTime(Date handoverTime) { this.handoverTime = handoverTime; }
}