package com.simats.pacu.network.models;

public class EpisodeRequest {
    private String patientId;
    private String doctorId;
    private String admissionDate;

    public EpisodeRequest(String patientId, String doctorId, String admissionDate) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.admissionDate = admissionDate;
    }
}
