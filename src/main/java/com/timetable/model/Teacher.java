package com.timetable.model;

import java.util.List;

public class Teacher {
    private String id;
    private String name;
    private String subject;
    private boolean canHandleLab;
    private List<String> preferredDays;
    private List<String> unavailableDays;
    private String preferredTimeSlot;   // "morning", "afternoon", "any"
    private int periodsPerWeekPerSection;
    private int labSessionsPerWeek;
    private String labSubject;

    public Teacher() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public boolean isCanHandleLab() { return canHandleLab; }
    public void setCanHandleLab(boolean canHandleLab) { this.canHandleLab = canHandleLab; }

    public List<String> getPreferredDays() { return preferredDays; }
    public void setPreferredDays(List<String> preferredDays) { this.preferredDays = preferredDays; }

    public List<String> getUnavailableDays() { return unavailableDays; }
    public void setUnavailableDays(List<String> unavailableDays) { this.unavailableDays = unavailableDays; }

    public String getPreferredTimeSlot() { return preferredTimeSlot; }
    public void setPreferredTimeSlot(String preferredTimeSlot) { this.preferredTimeSlot = preferredTimeSlot; }

    public int getPeriodsPerWeekPerSection() { return periodsPerWeekPerSection; }
    public void setPeriodsPerWeekPerSection(int periodsPerWeekPerSection) { this.periodsPerWeekPerSection = periodsPerWeekPerSection; }

    public int getLabSessionsPerWeek() { return labSessionsPerWeek; }
    public void setLabSessionsPerWeek(int labSessionsPerWeek) { this.labSessionsPerWeek = labSessionsPerWeek; }

    public String getLabSubject() { return labSubject; }
    public void setLabSubject(String labSubject) { this.labSubject = labSubject; }
}