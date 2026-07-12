package com.timetable.dto;

import com.timetable.model.CollegeConfig;
import com.timetable.model.Teacher;
import java.util.List;

public class TimetableRequest {
    private CollegeConfig collegeConfig;
    private List<Teacher> teachers;

    public TimetableRequest() {}

    public CollegeConfig getCollegeConfig() { return collegeConfig; }
    public void setCollegeConfig(CollegeConfig collegeConfig) { this.collegeConfig = collegeConfig; }

    public List<Teacher> getTeachers() { return teachers; }
    public void setTeachers(List<Teacher> teachers) { this.teachers = teachers; }
}