package com.group.educationalApp.app.api;

import java.util.List;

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