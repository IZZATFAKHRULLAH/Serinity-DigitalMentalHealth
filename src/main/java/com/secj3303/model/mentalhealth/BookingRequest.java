package com.secj3303.model.mentalhealth;

public class BookingRequest {
    private String studentId;
    private String counselorName; // <--- NEW FIELD
    private String dateTime; 
    private String notes;
    private String status;   // "Pending" or "Approved"

    // Updated Constructor including counselorName
    public BookingRequest(String studentId, String counselorName, String dateTime, String notes, String status) {
        this.studentId = studentId;
        this.counselorName = counselorName;
        this.dateTime = dateTime;
        this.notes = notes;
        this.status = status;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getCounselorName() { return counselorName; } // <--- New Getter
    public String getDateTime() { return dateTime; }
    public String getNotes() { return notes; }
    public String getStatus() { return status; }
}