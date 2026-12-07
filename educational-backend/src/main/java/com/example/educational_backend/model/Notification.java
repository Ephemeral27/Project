package com.example.educational_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long classroomId;
    private String studentId;
    private String studentName;
    private String activityName;
    private Integer pointsEarned;
    private String message;
    private boolean readStatus;
    private LocalDateTime createdAt;

    // Required by JPA
    public Notification() {
    }

    // Create a notification after activity completion
    public Notification(Student student,
                        String activityName) {

        this.classroomId = student.getClassroom().getId();
        this.studentId = student.getStudentId();
        this.studentName = student.getName();
        this.activityName = activityName;

        this.message = studentName
                + " has completed "
                + activityName;

        this.readStatus = false;
        this.createdAt = LocalDateTime.now();
    }
    
    public Notification(Student student,
            String activityName,
            int pointsEarned) {

this(student, activityName);

this.pointsEarned = pointsEarned;

this.message = studentName
    + " earned "
    + pointsEarned
    + " points for "
    + activityName;
}

    public Long getId() {
        return id;
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getActivityName() {
        return activityName;
    }
    
    public Integer getPointsEarned() {
        return pointsEarned;
    }

    public String getMessage() {
        return message;
    }

    public boolean isReadStatus() {
        return readStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Mark notification as read
    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }
}