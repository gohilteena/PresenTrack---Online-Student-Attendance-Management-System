package com.example.myapplication.models;

public class StudentAttendaceRecord {
    public String studentId;
    public int status; // 1 = present, 0 = absent

    public StudentAttendaceRecord(String studentId, int status) {
        this.studentId = studentId;
        this.status = status;
    }
}

