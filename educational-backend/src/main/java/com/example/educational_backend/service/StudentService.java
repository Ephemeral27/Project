package com.example.educational_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.educational_backend.model.Student;
import com.example.educational_backend.model.Classroom;
import com.example.educational_backend.model.DeletedStudent;

import com.example.educational_backend.repository.StudentRepository;
import com.example.educational_backend.repository.ClassroomRepository;
import com.example.educational_backend.repository.DeletedStudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final ClassroomRepository classroomRepository;
    private final DeletedStudentRepository deletedStudentRepository;

    // Constructor injection
    public StudentService(
            StudentRepository studentRepository,
            ClassroomRepository classroomRepository,
            DeletedStudentRepository deletedStudentRepository) {

        this.studentRepository = studentRepository;
        this.classroomRepository = classroomRepository;
        this.deletedStudentRepository = deletedStudentRepository;
    }

    // Register a new student
    public Student registerStudent(
            String name,
            String studentId,
            int grade,
            Long classroomId) {

        // Find the classroom
        Classroom classroom = classroomRepository
                .findById(classroomId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Classroom not found"));

        // Prevent duplicate student IDs
        if (studentRepository
                .existsByStudentIdAndClassroomId(
                    studentId, classroomId)) {

            throw new IllegalArgumentException(
                "Student ID already exists in this classroom");
        }

        // Create the student
        Student student = new Student(
                name, studentId, grade, classroom);

        // Save the student
        return studentRepository.save(student);
    }

    // Retrieve all students in a classroom
    public List<Student> getStudentsByClassroom(
            Long classroomId) {

        return studentRepository
                .findByClassroomId(classroomId);
    }

    // Delete a student and preserve a snapshot
    @Transactional
    public void deleteStudent(
            Long classroomId,
            String studentId) {

        // Find the student
        Student student = studentRepository
                .findByStudentIdAndClassroomId(
                    studentId, classroomId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Student not found in this classroom"));

        // Create a snapshot before deletion
        DeletedStudent snapshot =
                new DeletedStudent(student);

        // Save the snapshot
        deletedStudentRepository.save(snapshot);

        // Delete the original student
        studentRepository.delete(student);
    }

    // Check student login credentials
    public Student loginStudent(
            String studentId,
            String classroomCode) {

        return studentRepository
                .findByStudentIdAndClassroom_ClassroomCode(
                    studentId, classroomCode)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Invalid student ID or classroom code"));
    }
    
 // Update the student's cumulative activity score
    @Transactional
    public Student updateScore(
            Long classroomId,
            String studentId,
            String activityName,
            int points) {

        // Validate the points earned
        if (points <= 0) {
            throw new IllegalArgumentException(
                    "Points must be positive");
        }

        // Find the student
        Student student = studentRepository
                .findByStudentIdAndClassroomId(
                        studentId, classroomId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Student not found in this classroom"));

        // Update the corresponding activity score
        switch (activityName) {

            case "Estimation" -> {
                if (student.getGrade() != 1
                        && student.getGrade() != 2) {
                    throw new IllegalArgumentException(
                            "Activity not allowed for this grade");
                }

                student.setEstimationScore(
                        Math.addExact(
                            student.getEstimationScore(), points));
            }

            case "NumberRecognition" -> {
                if (student.getGrade() != 2) {
                    throw new IllegalArgumentException(
                            "Activity not allowed for this grade");
                }

                student.setRecognitionScore(
                        Math.addExact(
                            student.getRecognitionScore(), points));
            }

            default -> throw new IllegalArgumentException(
                    "Invalid activity name");
        }

        // Save the updated student
        return studentRepository.save(student);
    }
}