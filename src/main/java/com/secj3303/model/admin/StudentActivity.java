package com.secj3303.model.admin;

import java.time.LocalDate;

public class StudentActivity {
    private String studentId;
    private String activityType; // e.g., "Module", "Assessment"
    private String details;
    private LocalDate date;

    // Generate Getters and Setters, and a Constructor
    public StudentActivity(String studentId, String activityType, String details, LocalDate date) {
        this.studentId = studentId;
        this.activityType = activityType;
        this.details = details;
        this.date = date;
    }
    
    // Add getters here...
    public String getStudentId() { return studentId; }
    public String getActivityType() { return activityType; }
    public String getDetails() { return details; }
    public LocalDate getDate() { return date; }
}