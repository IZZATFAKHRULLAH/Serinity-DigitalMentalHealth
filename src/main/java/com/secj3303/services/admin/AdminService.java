package com.secj3303.services.admin;

import com.secj3303.model.admin.StudentActivity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service // This annotation tells Spring: "This is a Service Bean"
public class AdminService {

    // Method to get the list of activities (Simulating a Database query)
    public List<StudentActivity> getRecentActivities() {
        List<StudentActivity> activities = new ArrayList<>();
        
        // We can add a few more items here to make the table look fuller
        activities.add(new StudentActivity("#101", "Module", "Intro to Mindfulness", LocalDate.now()));
        activities.add(new StudentActivity("#102", "Assessment", "Wellness Check-in", LocalDate.now().minusDays(1)));
        activities.add(new StudentActivity("#105", "Journal", "Morning Reflection", LocalDate.now().minusDays(2)));
        activities.add(new StudentActivity("#108", "Module", "Anxiety Management", LocalDate.now().minusDays(3)));
        
        return activities;
    }

    // Logic to calculate stats (Simulating complex calculations)
    public int getActiveStudentCount() {
        return 12; // Let's change the number to prove the Service is working!
    }

    public double getAverageScore() {
        return 7.5; // Changed from 6.0
    }

    public String getTotalOnlineTime() {
        return "3.2h"; // Changed from 1.7h
    }
    
    // Example of dynamic logic: Count the actual list size
    public int getTotalActivitiesCount() {
        return getRecentActivities().size(); 
    }
}