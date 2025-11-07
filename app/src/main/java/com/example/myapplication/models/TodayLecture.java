package com.example.myapplication.models;
public class TodayLecture {
    private int id;
    private String className;
    private String subject;
    private int startTimeHour, startTimeMinute, endTimeHour, endTimeMinute;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getStartTimeHour() { return startTimeHour; }
    public void setStartTimeHour(int startTimeHour) { this.startTimeHour = startTimeHour; }

    public int getStartTimeMinute() { return startTimeMinute; }
    public void setStartTimeMinute(int startTimeMinute) { this.startTimeMinute = startTimeMinute; }

    public int getEndTimeHour() { return endTimeHour; }
    public void setEndTimeHour(int endTimeHour) { this.endTimeHour = endTimeHour; }

    public int getEndTimeMinute() { return endTimeMinute; }
    public void setEndTimeMinute(int endTimeMinute) { this.endTimeMinute = endTimeMinute; }
}
