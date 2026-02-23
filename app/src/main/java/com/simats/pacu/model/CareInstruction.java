package com.simats.pacu.model;

import java.util.Date;

public class CareInstruction {
    private String id;
    private String patientId;
    private String doctorId;
    private String category;
    private String priority;
    private String instructionText;
    private InstructionStatus status;
    private Date createdAt;
    private Date acknowledgedAt;
    private Date completedAt;

    public CareInstruction() {}

    public CareInstruction(String id, String patientId, String doctorId, String category, String priority, String instructionText, InstructionStatus status, Date createdAt, Date acknowledgedAt, Date completedAt) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.category = category;
        this.priority = priority;
        this.instructionText = instructionText;
        this.status = status;
        this.createdAt = createdAt;
        this.acknowledgedAt = acknowledgedAt;
        this.completedAt = completedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getInstructionText() { return instructionText; }
    public void setInstructionText(String instructionText) { this.instructionText = instructionText; }

    public InstructionStatus getStatus() { return status; }
    public void setStatus(InstructionStatus status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getAcknowledgedAt() { return acknowledgedAt; }
    public void setAcknowledgedAt(Date acknowledgedAt) { this.acknowledgedAt = acknowledgedAt; }

    public Date getCompletedAt() { return completedAt; }
    public void setCompletedAt(Date completedAt) { this.completedAt = completedAt; }

    @Override
    public String toString() {
        return "CareInstruction{" +
                "id='" + id + '\'' +
                ", patientId='" + patientId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", category='" + category + '\'' +
                ", priority='" + priority + '\'' +
                ", instructionText='" + instructionText + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", acknowledgedAt=" + acknowledgedAt +
                ", completedAt=" + completedAt +
                '}';
    }
}