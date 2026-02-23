package com.simats.pacu.database.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.simats.pacu.model.Role;

@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String name;
    private Role role;
    private String department;

    public UserEntity(String name, Role role, String department) {
        this.name = name;
        this.role = role;
        this.department = department;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}