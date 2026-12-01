package com.example.educational_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.educational_backend.model.Student;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentIdAndClassroomId(
            String studentId, Long classroomId);

    List<Student> findByClassroomId(Long classroomId);

    boolean existsByStudentIdAndClassroomId(
            String studentId, Long classroomId);

    // Find student using classroom code
    Optional<Student> findByStudentIdAndClassroom_ClassroomCode(
            String studentId, String classroomCode);
}