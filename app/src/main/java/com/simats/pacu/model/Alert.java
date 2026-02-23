package com.simats.pacu.model;

import java.util.Date;

public class Alert {
    private String id;
    private String patientId;
    private AlertSeverity severity;
    private String parameter;
    private double value;
    private double threshold;
    private String message;
    private Date timestamp;
    private boolean acknowledged;

    public Alert() {}

    public Alert(String id, String patientId, AlertSeverity severity, String parameter, double value, double threshold, String message, Date timestamp, boolean acknowledged) {
        this.id = id;
        this.patientId = patientId;
        this.severity = severity;
        this.parameter = parameter;
        this.value = value;
        this.threshold = threshold;
        this.message = message;
        this.timestamp = timestamp;
        this.acknowledged = acknowledged;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public AlertSeverity getSeverity() { return severity; }
    public void setSeverity(AlertSeverity severity) { this.severity = severity; }

    public String getParameter() { return parameter; }
    public void setParameter(String parameter) { this.parameter = parameter; }

    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }

    public double getThreshold() { return threshold; }
    public void setThreshold(double threshold) { this.threshold = threshold; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    public boolean isAcknowledged() { return acknowledged; }
    public void setAcknowledged(boolean acknowledged) { this.acknowledged = acknowledged; }

    @Override
    public String toString() {
        return "Alert{" +
                "id='" + id + '\'' +
                ", patientId='" + patientId + '\'' +
                ", severity=" + severity +
                ", parameter='" + parameter + '\'' +
                ", value=" + value +
                ", threshold=" + threshold +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                ", acknowledged=" + acknowledged +
                '}';
    }
}