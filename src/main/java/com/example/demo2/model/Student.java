package com.example.demo2.model;

public class Student {
    private String id;
    private String name;
    private double gpa;

    public Student() {}

    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }
    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id != null ? id.trim() : null; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name != null ? name.trim().replaceAll("\\s+"," ") : null; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public String getRank() {
        if (gpa >= 8.0) return "Giỏi";
        if (gpa >= 6.5) return "Khá";
        if (gpa >= 5.0) return "Trung bình";
        return "Yếu";
    }
}