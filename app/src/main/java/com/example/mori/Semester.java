package com.example.mori;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "semester")
public class Semester {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String startDate; // stored as "YYYY-MM-DD"

    public Semester(@NonNull String startDate) {
        this.startDate = startDate;
    }
}