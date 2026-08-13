package com.example.mori;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ClassSessionDao {

    @Insert
    void insert(ClassSession session);

    @Update
    void update(ClassSession session);

    // All sessions for one specific date (powers the calendar day view)
    @Query("SELECT * FROM class_session WHERE date = :date")
    List<ClassSession> getSessionsForDate(String date);

    // All sessions for one subject, for attendance calculation
    @Query("SELECT * FROM class_session WHERE subjectId = :subjectId")
    List<ClassSession> getSessionsForSubject(int subjectId);

    // Every session, for overall attendance calculation
    @Query("SELECT * FROM class_session")
    List<ClassSession> getAllSessions();

    @Query("DELETE FROM class_session")
    void deleteAll();
}