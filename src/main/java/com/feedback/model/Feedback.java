package com.feedback.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Feedback {
    private final String studentName;
    private final String course;
    private final int rating;
    private final String comments;
    private final String submittedAt;

    public Feedback(String studentName, String course, int rating, String comments) {
        this.studentName = studentName;
        this.course = course;
        this.rating = rating;
        this.comments = comments;
        this.submittedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    public String getStudentName() { return studentName; }
    public String getCourse() { return course; }
    public int getRating() { return rating; }
    public String getComments() { return comments; }
    public String getSubmittedAt() { return submittedAt; }
}