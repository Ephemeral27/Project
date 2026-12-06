package com.group.educationalApp.app.api;

    public record LoginRequest(
            String studentId,
            String classroomCode
    ) {}

