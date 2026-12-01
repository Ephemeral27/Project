package com.example.educational_backend.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "classrooms")

public class Classroom {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	    @Column(nullable = false, unique = true)
	    private String classroomCode;

	    public Classroom() {
	    }

	    public Classroom(String name, String classroomCode) {
	        this.name = name;
	        this.classroomCode = classroomCode;
	    }

	    public Long getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getClassroomCode() {
	        return classroomCode;
	    }

	    public void setClassroomCode(String classroomCode) {
	        this.classroomCode = classroomCode;
	    }
	}


