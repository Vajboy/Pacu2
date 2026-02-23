package com.simats.pacu.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.simats.pacu.database.entity.VitalSignsEntity;
import java.util.List;

@Dao
public interface VitalSignsDao {
    @Insert
    void insert(VitalSignsEntity vitalSigns);

    @Update
    void update(VitalSignsEntity vitalSigns);

    @Delete
    void delete(VitalSignsEntity vitalSigns);

    @Query("SELECT * FROM vital_signs")
    List<VitalSignsEntity> getAll();

    @Query("SELECT * FROM vital_signs WHERE id = :id")
    VitalSignsEntity getById(int id);

    @Query("SELECT * FROM vital_signs WHERE patientId = :patientId ORDER BY recordedAt DESC")
    List<VitalSignsEntity> getByPatientId(int patientId);
}