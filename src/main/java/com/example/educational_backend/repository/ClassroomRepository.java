package com.example.educational_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.educational_backend.model.Classroom;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
	
    boolean existsByClassroomCode(String classroomCode);

}


