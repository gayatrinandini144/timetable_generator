package com.timetable.model;

public class TimetableEntry {
    private String day;
    private String section;
    private TimeSlot timeSlot;
    private String subject;
    private String teacherName;
    private String teacherId;
    private String type;   // "theory", "lab", "lunch", "break", "free"

    public TimetableEntry() {}

    public TimetableEntry(String day, String section, TimeSlot timeSlot,
                          String subject, String teacherName, String teacherId, String type) {
        this.day = day;
        this.section = section;
        this.timeSlot = timeSlot;
        this.subject = subject;
        this.teacherName = teacherName;
        this.teacherId = teacherId;
        this.type = type;
    }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public TimeSlot getTimeSlot() { return timeSlot; }
    public void setTimeSlot(TimeSlot timeSlot) { this.timeSlot = timeSlot; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getTeacherId() { return teacherId; }
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}