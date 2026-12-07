package com.group.educationalApp.app.api;


public class StudentSession {
	


	    private static LoginResponse currentStudent;

	    private StudentSession() {}

	    // Store the logged-in student
	    public static void setStudent(LoginResponse student) {
	        currentStudent = student;
	    }

	    // Retrieve the logged-in student
	    public static LoginResponse getStudent() {
	        return currentStudent;
	    }

	    // Check whether a student is logged in
	    public static boolean isLoggedIn() {
	        return currentStudent != null;
	    }

	    // Clear session when logging out
	    public static void clear() {
	        currentStudent = null;
	    }
	}


