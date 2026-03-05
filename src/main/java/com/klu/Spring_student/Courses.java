package com.klu.Spring_student;
public class Courses{
    private String courseName;
    private int duration;   // duration in months
    // Constructor Injection
    public Courses(String courseName, int duration) {
        this.courseName = courseName;
 this.duration = duration;
    }
    // Getters (optional but good practice)
    public String getCourseName() {
        return courseName;
    }
    public int getDuration() {
        return duration;
    }
@Override
    public String toString() {
        return courseName + " (" + duration + " months)";
    }
}
