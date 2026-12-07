package com.example.educational_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "deleted_students")
public class DeletedStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long originalStudentId;
    private String name;
    private String studentId;
    private int grade;
    private Long classroomId;
    private String classroomCode;
    private int estimationScore;
    private int recognitionScore;
    private LocalDateTime deletedAt;
    

    // Required by JPA
    public DeletedStudent() {
    }

    // Create a snapshot of the student
    public DeletedStudent(Student student) {
        this.originalStudentId = student.getId();
        this.name = student.getName();
        this.studentId = student.getStudentId();
        this.grade = student.getGrade();
        this.estimationScore = student.getEstimationScore();
        this.recognitionScore = student.getRecognitionScore();
        this.classroomId = student.getClassroom().getId();
        this.classroomCode = student.getClassroom().getClassroomCode();
        this.deletedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getOriginalStudentId() {
        return originalStudentId;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getGrade() {
        return grade;
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public String getClassroomCode() {
        return classroomCode;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }
    
    public int getEstimationScore() {
        return estimationScore;
    }

    public int getRecognitionScore() {
        return recognitionScore;
    }
}

