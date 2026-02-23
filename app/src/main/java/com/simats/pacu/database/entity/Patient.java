package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.PatientStatus;

@Entity(tableName = "patients")
public class Patient {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private int age;
    private String gender;
    private String bedNumber;
    private String diagnosis;
    private PatientStatus status;

    public Patient(String name, int age, String gender, String bedNumber, String diagnosis, PatientStatus status) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.bedNumber = bedNumber;
        this.diagnosis = diagnosis;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public PatientStatus getStatus() { return status; }
    public void setStatus(PatientStatus status) { this.status = status; }
}