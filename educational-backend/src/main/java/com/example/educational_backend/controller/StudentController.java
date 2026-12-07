package com.example.educational_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.educational_backend.model.Student;
import com.example.educational_backend.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register a student
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student registerStudent(
            @RequestBody StudentRequest request) {

        return studentService.registerStudent(
                request.name(),
                request.studentId(),
                request.grade(),
                request.classroomId());
    }

    // Retrieve students from a classroom
    @GetMapping("/classroom/{classroomId}")
    public List<Student> getStudents(
            @PathVariable Long classroomId) {

        return studentService
                .getStudentsByClassroom(classroomId);
    }

    // Delete a student
    @DeleteMapping("/classroom/{classroomId}/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(
            @PathVariable Long classroomId,
            @PathVariable String studentId) {

        studentService.deleteStudent(
                classroomId, studentId);
    }

    // Data received from the frontend
    public record StudentRequest(
            String name,
            String studentId,
            int grade,
            Long classroomId
    ) {}

    // Handle student-related errors
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleStudentError(
            IllegalArgumentException ex) {

        if (ex.getMessage().contains("not found")) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.getMessage());
    }

    // Student login
    @PostMapping("/login")
    public ResponseEntity<?> loginStudent(
            @RequestBody LoginRequest request) {

        try {
            Student student = studentService.loginStudent(
                    request.studentId(),
                    request.classroomCode());

            // Determine allowed activities by grade
            List<String> activities = switch (student.getGrade()) {
                case 1 -> List.of("Estimation");
                case 2 -> List.of(
                        "Estimation", "NumberRecognition");
                default -> List.of();
            };

            // Return student information and cumulative scores
            return ResponseEntity.ok(
                    new LoginResponse(
                            student.getId(),
                            student.getName(),
                            student.getStudentId(),
                            student.getGrade(),
                            student.getClassroom().getId(),
                            student.getClassroom().getClassroomCode(),
                            student.getEstimationScore(),
                            student.getRecognitionScore(),
                            activities
                    )
            );

        } catch (IllegalArgumentException ex) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(ex.getMessage());
        }
    }

    // Data received from JavaFX
    public record LoginRequest(
            String studentId,
            String classroomCode
    ) {}

    // Data returned to JavaFX
    public record LoginResponse(
            Long id,
            String name,
            String studentId,
            int grade,
            Long classroomId,
            String classroomCode,
            int estimationScore,
            int recognitionScore,
            List<String> allowedActivities
    ) {}
}