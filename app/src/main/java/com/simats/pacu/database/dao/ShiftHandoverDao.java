package com.simats.pacu.database.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.simats.pacu.database.entity.ShiftHandoverEntity;
import java.util.List;

@Dao
public interface ShiftHandoverDao {
    @Insert
    void insert(ShiftHandoverEntity handover);

    @Update
    void update(ShiftHandoverEntity handover);

    @Delete
    void delete(ShiftHandoverEntity handover);

    @Query("SELECT * FROM shift_handovers")
    List<ShiftHandoverEntity> getAll();

    @Query("SELECT * FROM shift_handovers WHERE id = :id")
    ShiftHandoverEntity getById(int id);
}