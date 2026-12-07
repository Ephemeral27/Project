package com.group.educationalApp.app.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ApiClient {

    private static final String BASE_URL =
            "http://localhost:8080/api/students";

    private final HttpClient client;
    private final ObjectMapper mapper;

    public ApiClient() {
        client = HttpClient.newHttpClient();
        mapper = new ObjectMapper();
    }

    public LoginResponse login(
            String studentId,
            String classroomCode
    ) throws IOException, InterruptedException {

        // Create the request object
        LoginRequest loginRequest =
                new LoginRequest(studentId, classroomCode);

        // Convert Java object into JSON
        String json = mapper.writeValueAsString(loginRequest);

        // Build HTTP request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        // Send request and receive response
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Check if login succeeded
        if (response.statusCode() == 200) {

            return mapper.readValue(
                    response.body(),
                    LoginResponse.class
            );

        } else {

            throw new RuntimeException(
                    "Login failed: " + response.body()
            );
        }
    }
    
 // Data sent to the backend after an activity
    public record ScoreRequest(
        Long classroomId,
        String studentId,
        String activityName,
        int pointsEarned
    ) {}

    // Submit earned points and trigger a notification
    public void submitScore(
        Long classroomId,
        String studentId,
        String activityName,
        int pointsEarned
    ) throws IOException, InterruptedException {

        ScoreRequest scoreRequest = new ScoreRequest(
            classroomId,
            studentId,
            activityName,
            pointsEarned
        );

        // Convert request into JSON
        String json = mapper.writeValueAsString(scoreRequest);

        // Build HTTP request
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(
                "http://localhost:8080/api/notifications"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        // Send request to the backend
        HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
        );

        // Check whether submission succeeded
        if (response.statusCode() != 201) {
            throw new RuntimeException(
                "Score submission failed: " + response.body()
            );
        }
    }
}