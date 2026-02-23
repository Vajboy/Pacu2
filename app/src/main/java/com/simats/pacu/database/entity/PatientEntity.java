package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.PatientStatus;
import java.util.Date;

@Entity(tableName = "patients")
public class PatientEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private int age;
    private String gender;
    private Date admissionDate;
    private PatientStatus status;

    public PatientEntity(String name, int age, String gender, Date admissionDate, PatientStatus status) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.admissionDate = admissionDate;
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
    public Date getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(Date admissionDate) { this.admissionDate = admissionDate; }
    public PatientStatus getStatus() { return status; }
    public void setStatus(PatientStatus status) { this.status = status; }
}