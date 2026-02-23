package com.simats.pacu.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.simats.pacu.database.entity.PatientEntity;
import java.util.List;

@Dao
public interface PatientDao {
    @Insert
    long insert(PatientEntity patient);

    @Update
    void update(PatientEntity patient);

    @Delete
    void delete(PatientEntity patient);

    @Query("SELECT * FROM patients")
    List<PatientEntity> getAll();

    @Query("SELECT * FROM patients WHERE id = :id")
    PatientEntity getById(int id);
}