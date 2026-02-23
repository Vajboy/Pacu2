package com.simats.pacu.model;

import java.util.Date;

public class ShiftHandover {
    private String id;
    private String patientId;
    private String outgoingNurseId;
    private String incomingNurseId;
    private String notes;
    private HandoverStatus status;
    private Date createdAt;
    private Date confirmedAt;

    public ShiftHandover() {}

    public ShiftHandover(String id, String patientId, String outgoingNurseId, String incomingNurseId, String notes, HandoverStatus status, Date createdAt, Date confirmedAt) {
        this.id = id;
        this.patientId = patientId;
        this.outgoingNurseId = outgoingNurseId;
        this.incomingNurseId = incomingNurseId;
        this.notes = notes;
        this.status = status;
        this.createdAt = createdAt;
        this.confirmedAt = confirmedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getOutgoingNurseId() { return outgoingNurseId; }
    public void setOutgoingNurseId(String outgoingNurseId) { this.outgoingNurseId = outgoingNurseId; }

    public String getIncomingNurseId() { return incomingNurseId; }
    public void setIncomingNurseId(String incomingNurseId) { this.incomingNurseId = incomingNurseId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public HandoverStatus getStatus() { return status; }
    public void setStatus(HandoverStatus status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getConfirmedAt() { return confirmedAt; }
    public void setConfirmedAt(Date confirmedAt) { this.confirmedAt = confirmedAt; }

    @Override
    public String toString() {
        return "ShiftHandover{" +
                "id='" + id + '\'' +
                ", patientId='" + patientId + '\'' +
                ", outgoingNurseId='" + outgoingNurseId + '\'' +
                ", incomingNurseId='" + incomingNurseId + '\'' +
                ", notes='" + notes + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", confirmedAt=" + confirmedAt +
                '}';
    }
}