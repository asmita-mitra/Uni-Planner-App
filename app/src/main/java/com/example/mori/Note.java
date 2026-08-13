package com.example.mori;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "note")
public class Note {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String displayName; // e.g. "Chapter 3 - Data Structures"

    @NonNull
    public String fileUri; // the saved link to the file on your phone

    public Integer subjectId; // optional link to a Subject (nullable)

    public Note(@NonNull String displayName, @NonNull String fileUri, Integer subjectId) {
        this.displayName = displayName;
        this.fileUri = fileUri;
        this.subjectId = subjectId;
    }
}