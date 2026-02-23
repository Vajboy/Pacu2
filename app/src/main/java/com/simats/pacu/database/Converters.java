package com.simats.pacu.database;

import androidx.room.TypeConverter;
import com.simats.pacu.model.AlertType;
import com.simats.pacu.model.PatientStatus;
import com.simats.pacu.model.Role;
import com.simats.pacu.model.ShiftStatus;
import java.util.Date;

public class Converters {
    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static String fromRole(Role role) {
        return role == null ? null : role.name();
    }

    @TypeConverter
    public static Role toRole(String role) {
        return role == null ? null : Role.valueOf(role);
    }

    @TypeConverter
    public static String fromPatientStatus(PatientStatus status) {
        return status == null ? null : status.name();
    }

    @TypeConverter
    public static PatientStatus toPatientStatus(String status) {
        return status == null ? null : PatientStatus.valueOf(status);
    }

    @TypeConverter
    public static String fromAlertType(AlertType type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static AlertType toAlertType(String type) {
        return type == null ? null : AlertType.valueOf(type);
    }

    @TypeConverter
    public static String fromShiftStatus(ShiftStatus status) {
        return status == null ? null : status.name();
    }

    @TypeConverter
    public static ShiftStatus toShiftStatus(String status) {
        return status == null ? null : ShiftStatus.valueOf(status);
    }
}