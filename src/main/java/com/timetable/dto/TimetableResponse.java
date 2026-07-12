package com.timetable.dto;

import com.timetable.model.TimeSlot;
import com.timetable.model.TimetableEntry;
import java.util.List;
import java.util.Map;

public class TimetableResponse {
    private boolean success;
    private String message;
    private List<TimeSlot> timeSlots;
    private Map<String, Map<String, List<TimetableEntry>>> timetable;
    private Map<String, Map<String, List<TimetableEntry>>> teacherTimetable;
    private List<String> warnings;

    public TimetableResponse() {}

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public List<TimeSlot> getTimeSlots() { return timeSlots; }
    public void setTimeSlots(List<TimeSlot> timeSlots) { this.timeSlots = timeSlots; }

    public Map<String, Map<String, List<TimetableEntry>>> getTimetable() { return timetable; }
    public void setTimetable(Map<String, Map<String, List<TimetableEntry>>> timetable) { this.timetable = timetable; }

    public Map<String, Map<String, List<TimetableEntry>>> getTeacherTimetable() { return teacherTimetable; }
    public void setTeacherTimetable(Map<String, Map<String, List<TimetableEntry>>> teacherTimetable) { this.teacherTimetable = teacherTimetable; }

    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }
}