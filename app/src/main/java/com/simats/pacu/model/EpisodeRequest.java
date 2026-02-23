package com.simats.pacu.model;

public class EpisodeRequest {
    public String hospitalPatientId;
    public String bedNo;

    public EpisodeRequest(String hospitalPatientId, String bedNo) {
        this.hospitalPatientId = hospitalPatientId;
        this.bedNo = bedNo;
    }
}
