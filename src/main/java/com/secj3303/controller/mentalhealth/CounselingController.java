package com.secj3303.controller.mentalhealth;

import com.secj3303.model.mentalhealth.BookingRequest;
import com.secj3303.model.mentalhealth.Counselor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/counseling")
public class CounselingController {

    // --- 1. MENTAL HEALTH PROFESSIONAL: View Schedule ---
    @GetMapping("/schedule")
    public String showSchedule(Model model) {
        List<BookingRequest> requests = new ArrayList<>();
        // Updated to include Counselor Name (even if MHP doesn't strictly need to see their own name)
        requests.add(new BookingRequest("#2045", "Dr. Sarah", "Fri Nov 10 2023, 11:00 AM", "Feeling very anxious.", "Pending"));
        requests.add(new BookingRequest("#1872", "Dr. Sarah", "Fri Nov 10 2023, 2:00 PM", null, "Approved"));
        requests.add(new BookingRequest("#3109", "Dr. Sarah", "Sat Nov 11 2023, 9:00 AM", "Just need to talk.", "Pending"));

        model.addAttribute("bookingList", requests);
        return "mentalhealth/schedule";
    }

    // --- 2. STUDENT: Book a Session ---
    @GetMapping("/book")
    public String showStudentBooking(Model model) {
        List<Counselor> counselors = new ArrayList<>();
        counselors.add(new Counselor("Leanna Hennesy", "Relationship Counsellor", 4.6, 67, "https://randomuser.me/api/portraits/women/44.jpg"));
        counselors.add(new Counselor("Joslyn Abdul Hameed", "Trauma Counsellor", 4.6, 88, "https://randomuser.me/api/portraits/women/65.jpg"));
        counselors.add(new Counselor("Dr. Sarah Smith", "Anxiety Specialist", 4.9, 120, "https://randomuser.me/api/portraits/women/23.jpg"));

        model.addAttribute("counselorList", counselors);
        return "student/student_schedule";
    }

    // --- 3. NEW: STUDENT: View My Appointments ---
    @GetMapping("/student/appointments")
    public String showStudentAppointments(Model model) {
        List<BookingRequest> myBookings = new ArrayList<>();
        
        // Mock Data: These are the appointments the logged-in student has made
        myBookings.add(new BookingRequest("Me", "Dr. Sarah Smith", "Fri Nov 10, 2:00 PM", "Stress management", "Approved"));
        myBookings.add(new BookingRequest("Me", "Leanna Hennesy", "Mon Nov 13, 9:30 AM", "Family issues", "Pending"));

        model.addAttribute("myBookings", myBookings);
        return "student/student_appointments";
    }

    // --- 4. SHARED: The Waiting Room (Lobby) ---
    @GetMapping("/session/waiting")
    public String showWaitingRoom(@RequestParam(defaultValue = "student") String role, Model model) {
        if (role.equals("pro")) {
            model.addAttribute("title", "Ready for Session?");
            model.addAttribute("subtitle", "Student #2045 is waiting in the lobby.");
            model.addAttribute("personName", "Student #2045");
            model.addAttribute("buttonText", "Start Session");
        } else {
            model.addAttribute("title", "Your Session");
            model.addAttribute("subtitle", "Dr. Fathima is ready for you.");
            model.addAttribute("personName", "Dr. Fathima");
            model.addAttribute("buttonText", "Join Session");
        }
        return "mentalhealth/waiting_room";
    }

    // --- 5. SHARED: The Live Video Call ---
    @GetMapping("/session/live")
    public String showVideoCall() {
        return "mentalhealth/video_call";
    }
}