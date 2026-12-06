package com.group.educationalApp.app.api;
import java.util.List;

public record LoginResponse(
        Long id,
        String name,
        String studentId,
        int grade,
        String classroomCode,
        List<String> allowedActivities
) {}
