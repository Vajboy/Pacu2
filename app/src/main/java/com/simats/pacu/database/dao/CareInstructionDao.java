package com.simats.pacu.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.simats.pacu.database.entity.CareInstructionEntity;
import java.util.List;

@Dao
public interface CareInstructionDao {
    @Insert
    void insert(CareInstructionEntity instruction);

    @Update
    void update(CareInstructionEntity instruction);

    @Delete
    void delete(CareInstructionEntity instruction);

    @Query("SELECT * FROM care_instructions")
    List<CareInstructionEntity> getAll();

    @Query("SELECT * FROM care_instructions WHERE id = :id")
    CareInstructionEntity getById(int id);

    @Query("SELECT * FROM care_instructions WHERE patientId = :patientId ORDER BY createdAt DESC")
    List<CareInstructionEntity> getByPatientId(int patientId);
}