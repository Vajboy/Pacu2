package com.simats.pacu.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.simats.pacu.database.dao.*;
import com.simats.pacu.database.entity.*;
import com.simats.pacu.model.*;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        UserEntity.class,
        PatientEntity.class,
        VitalSignsEntity.class,
        CareInstructionEntity.class,
        AlertEntity.class,
        ShiftHandoverEntity.class
}, version = 1, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {

    public abstract UserDao userDao();
    public abstract PatientDao patientDao();
    public abstract VitalSignsDao vitalSignsDao();
    public abstract CareInstructionDao careInstructionDao();
    public abstract AlertDao alertDao();
    public abstract ShiftHandoverDao shiftHandoverDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "pacu_database")
                            .addCallback(sRoomDatabaseCallback)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);

            databaseWriteExecutor.execute(() -> {
                UserDao userDao = INSTANCE.userDao();
                PatientDao patientDao = INSTANCE.patientDao();
                VitalSignsDao vitalSignsDao = INSTANCE.vitalSignsDao();
                AlertDao alertDao = INSTANCE.alertDao();

                // 1. Insert Mock Users
                userDao.insert(new UserEntity("Dr. Smith", com.simats.pacu.model.Role.DOCTOR, "PACU Dept"));
                userDao.insert(new UserEntity("Nurse Joy", com.simats.pacu.model.Role.NURSE, "PACU Dept"));

                // 2. Insert Mock Patients
                long patient1Id = patientDao.insert(new PatientEntity("John Doe", 45, "Male", new Date(), PatientStatus.RECOVERING));
                long patient2Id = patientDao.insert(new PatientEntity("Jane Roe", 32, "Female", new Date(), PatientStatus.CRITICAL));

                // 3. Insert Mock Vital Signs
                vitalSignsDao.insert(new VitalSignsEntity((int)patient1Id, 75, 120, 80, 98.5, 36.6, new Date()));
                vitalSignsDao.insert(new VitalSignsEntity((int)patient2Id, 110, 90, 60, 91.0, 38.2, new Date()));

                // 4. Insert Mock Alerts
                alertDao.insert(new AlertEntity((int)patient2Id, "Low SpO2 detected!", AlertType.CRITICAL, new Date()));
                alertDao.insert(new AlertEntity((int)patient1Id, "Patient stable post-op", AlertType.INFO, new Date()));
            });
        }
    };
}