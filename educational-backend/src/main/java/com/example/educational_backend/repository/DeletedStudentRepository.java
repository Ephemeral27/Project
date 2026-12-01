
package com.example.educational_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.educational_backend.model.DeletedStudent;

public interface DeletedStudentRepository
        extends JpaRepository<DeletedStudent, Long> {

}

