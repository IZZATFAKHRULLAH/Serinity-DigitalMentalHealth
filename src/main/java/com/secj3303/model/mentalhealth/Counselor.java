package com.secj3303.model.mentalhealth;

public class Counselor {
    private String name;
    private String specialty;
    private double rating;
    private int reviewCount;
    private String imageUrl; // URL to their photo

    public Counselor(String name, String specialty, double rating, int reviewCount, String imageUrl) {
        this.name = name;
        this.specialty = specialty;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.imageUrl = imageUrl;
    }

    // Getters
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public double getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public String getImageUrl() { return imageUrl; }
}