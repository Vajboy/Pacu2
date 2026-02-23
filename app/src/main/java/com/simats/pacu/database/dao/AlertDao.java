package com.simats.pacu.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.simats.pacu.database.entity.AlertEntity;
import java.util.List;

@Dao
public interface AlertDao {
    @Insert
    void insert(AlertEntity alert);

    @Update
    void update(AlertEntity alert);

    @Delete
    void delete(AlertEntity alert);

    @Query("SELECT * FROM alerts")
    List<AlertEntity> getAll();

    @Query("SELECT * FROM alerts WHERE id = :id")
    AlertEntity getById(int id);

    @Query("SELECT * FROM alerts WHERE patientId = :patientId ORDER BY createdAt DESC")
    List<AlertEntity> getByPatientId(int patientId);
}