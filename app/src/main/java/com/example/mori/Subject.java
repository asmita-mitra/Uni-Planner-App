package com.example.mori;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "subject")
public class Subject {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String name; // e.g. "Data Structures"

    public int dayOfWeek; // 1 = Monday, 2 = Tuesday, ... 7 = Sunday

    @NonNull
    public String startTime; // stored as "HH:MM", 24-hour format e.g. "10:00"

    @NonNull
    public String endTime; // stored as "HH:MM"

    @NonNull
    public String color; // hex code e.g. "#FFD6E8" for your cute pastel UI

    public Subject(@NonNull String name, int dayOfWeek, @NonNull String startTime,
                   @NonNull String endTime, @NonNull String color) {
        this.name = name;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.color = color;
    }
}