package com.timetable.model;

import java.util.List;

public class CollegeConfig {
    private String collegeName;
    private String startTime;
    private String endTime;
    private int periodDurationMins;
    private int breakDurationMins;
    private String lunchStartTime;
    private int lunchDurationMins;
    private List<String> workingDays;
    private int numberOfSections;
    private List<String> sectionNames;
    private int labDurationMins;

    public CollegeConfig() {}

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public int getPeriodDurationMins() { return periodDurationMins; }
    public void setPeriodDurationMins(int periodDurationMins) { this.periodDurationMins = periodDurationMins; }

    public int getBreakDurationMins() { return breakDurationMins; }
    public void setBreakDurationMins(int breakDurationMins) { this.breakDurationMins = breakDurationMins; }

    public String getLunchStartTime() { return lunchStartTime; }
    public void setLunchStartTime(String lunchStartTime) { this.lunchStartTime = lunchStartTime; }

    public int getLunchDurationMins() { return lunchDurationMins; }
    public void setLunchDurationMins(int lunchDurationMins) { this.lunchDurationMins = lunchDurationMins; }

    public List<String> getWorkingDays() { return workingDays; }
    public void setWorkingDays(List<String> workingDays) { this.workingDays = workingDays; }

    public int getNumberOfSections() { return numberOfSections; }
    public void setNumberOfSections(int numberOfSections) { this.numberOfSections = numberOfSections; }

    public List<String> getSectionNames() { return sectionNames; }
    public void setSectionNames(List<String> sectionNames) { this.sectionNames = sectionNames; }

    public int getLabDurationMins() { return labDurationMins; }
    public void setLabDurationMins(int labDurationMins) { this.labDurationMins = labDurationMins; }
}