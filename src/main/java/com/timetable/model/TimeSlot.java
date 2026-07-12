package com.timetable.model;

public class TimeSlot {
    private String startTime;
    private String endTime;
    private String type;      // "period", "lunch", "break", "lab"
    private int periodNumber; // 0 for lunch/break

    public TimeSlot() {}

    public TimeSlot(String startTime, String endTime, String type, int periodNumber) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.type = type;
        this.periodNumber = periodNumber;
    }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getPeriodNumber() { return periodNumber; }
    public void setPeriodNumber(int periodNumber) { this.periodNumber = periodNumber; }

    public String getLabel() {
        if ("lunch".equals(type)) return "Lunch Break";
        if ("break".equals(type)) return "Short Break";
        if ("lab".equals(type))   return "Lab";
        return "Period " + periodNumber;
    }
}