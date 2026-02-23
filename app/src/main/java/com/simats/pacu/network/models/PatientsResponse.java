package com.simats.pacu.network.models;

import java.util.List;

public class PatientsResponse {
    public List<PatientData> patients;
    
    public static class PatientData {
        public String id;
        public String hospitalPatientId;
        public String name;
        public Integer age;
        public String gender;
        public String createdAt;
    }
}
