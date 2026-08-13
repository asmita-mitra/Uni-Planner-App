package com.example.mori;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import androidx.annotation.NonNull;

@Entity(
        tableName = "class_session",
        foreignKeys = @ForeignKey(
                entity = Subject.class,
                parentColumns = "id",
                childColumns = "subjectId",
                onDelete = ForeignKey.CASCADE
        )
)
public class ClassSession {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int subjectId; // links to Subject.id

    @NonNull
    public String date; // stored as "YYYY-MM-DD"

    @NonNull
    public String status; // "pending", "completed", "cancelled", "skipped"

    public boolean isExtra; // true if manually added, not from weekly recurrence

    public ClassSession(int subjectId, @NonNull String date, @NonNull String status, boolean isExtra) {
        this.subjectId = subjectId;
        this.date = date;
        this.status = status;
        this.isExtra = isExtra;
    }
}