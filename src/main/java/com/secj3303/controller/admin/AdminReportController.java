package com.secj3303.controller.admin;

import com.secj3303.model.admin.StudentActivity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("/admin")
@Controller
public class AdminReportController {

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // --- LOGIC IS HERE (No Service needed) ---

        // 1. Create the Data List
        List<StudentActivity> activities = new ArrayList<>();
        activities.add(new StudentActivity("#101", "Module", "Intro to Mindfulness", LocalDate.now()));
        activities.add(new StudentActivity("#102", "Assessment", "Wellness Check-in", LocalDate.now().minusDays(1)));
        activities.add(new StudentActivity("#105", "Journal", "Morning Reflection", LocalDate.now().minusDays(2))); // Added new row
        activities.add(new StudentActivity("#108", "Module", "Anxiety Management", LocalDate.now().minusDays(3))); // Added new row

        // 2. Calculate Stats (Simulated)
        int activeStudents = 12; // Updated number
        double avgScore = 7.5;   // Updated number
        int totalActivities = activities.size(); // Dynamic calculation based on list size
        String onlineTime = "3.2h";

        // 3. Send to View
        model.addAttribute("activeCount", activeStudents);
        model.addAttribute("avgScore", avgScore);
        model.addAttribute("totalActivities", totalActivities);
        model.addAttribute("onlineTime", onlineTime);
        model.addAttribute("activityList", activities);

        return "admin/dashboard"; // Loads dashboard.html
    }
}