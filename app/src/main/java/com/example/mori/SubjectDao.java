package com.example.mori;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface SubjectDao {

    @Insert
    void insert(Subject subject);

    @Query("SELECT * FROM subject ORDER BY dayOfWeek, startTime")
    List<Subject> getAllSubjects();

    @Delete
    void delete(Subject subject);

    @Query("DELETE FROM subject")
    void deleteAll();
}