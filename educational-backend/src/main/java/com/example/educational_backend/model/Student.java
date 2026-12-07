package com.example.educational_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String studentId;

    @Column(nullable = false)
    private int grade;
    
    @Column(nullable = false, columnDefinition = "integer default 0")
    private int estimationScore = 0;

    @Column(nullable = false, columnDefinition = "integer default 0")
    private int recognitionScore = 0;

    @ManyToOne
    @JoinColumn(name = "classroom_id", nullable = false)
    private Classroom classroom;

    // Default constructor required by JPA
    public Student() {
    }

    // Constructor
    public Student(String name, String studentId,
                   int grade, Classroom classroom) {
        this.name = name;
        this.studentId = studentId;
        this.grade = grade;
        this.classroom = classroom;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }
    public int getEstimationScore() {
        return estimationScore;
    }

    public void setEstimationScore(int estimationScore) {
        this.estimationScore = estimationScore;
    }

    public int getRecognitionScore() {
        return recognitionScore;
    }

    public void setRecognitionScore(int recognitionScore) {
        this.recognitionScore = recognitionScore;
    }
}