package com.group.educationalApp.app.api;

import java.io.IOException;

public class ScoreService {
	

	    private static final ApiClient apiClient = new ApiClient();

	    private ScoreService() {}

	    // Submit points earned by the logged-in student
	    public static void submitScore(
	            String activityName,
	            int pointsEarned
	    ) throws IOException, InterruptedException {

	        LoginResponse student = StudentSession.getStudent();

	        if (student == null) {
	            throw new IllegalStateException(
	                "No student is logged in."
	            );
	        }

	        apiClient.submitScore(
	            student.classroomId(),
	            student.studentId(),
	            activityName,
	            pointsEarned
	        );
	    }
	}


