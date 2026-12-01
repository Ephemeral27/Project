package com.example.educational_backend.service;


import java.security.SecureRandom;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.educational_backend.model.Classroom;
import com.example.educational_backend.repository.ClassroomRepository;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private final SecureRandom random = new SecureRandom();

    public ClassroomService(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    public Classroom createClassroom(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Classroom name cannot be empty");
        }

        String code = generateUniqueCode();

        Classroom classroom = new Classroom(name, code);

        return classroomRepository.save(classroom);
    }

    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    private String generateUniqueCode() {

        String code;

        do {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < 6; i++) {
                int index = random.nextInt(CHARACTERS.length());
                builder.append(CHARACTERS.charAt(index));
            }

            code = builder.toString();

        } while (classroomRepository.existsByClassroomCode(code));

        return code;
    }
}

