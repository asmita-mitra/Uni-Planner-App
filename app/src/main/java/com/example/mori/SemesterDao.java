package com.example.mori;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface SemesterDao {

    @Insert
    void insert(Semester semester);

    @Query("SELECT * FROM semester LIMIT 1")
    Semester getCurrentSemester();

    @Query("DELETE FROM semester")
    void deleteAll();
}