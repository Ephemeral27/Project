package com.example.educational_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.educational_backend.model.Notification;
import com.example.educational_backend.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    // Constructor injection
    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    // Update score and create notification
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Notification createNotification(
            @RequestBody NotificationRequest request) {

        return notificationService.createNotification(
                request.classroomId(),
                request.studentId(),
                request.activityName(),
                request.pointsEarned());
    }

    // Retrieve all classroom notifications
    @GetMapping("/classroom/{classroomId}")
    public List<Notification> getNotifications(
            @PathVariable Long classroomId) {

        return notificationService
                .getNotifications(classroomId);
    }

    // Retrieve unread classroom notifications
    @GetMapping("/classroom/{classroomId}/unread")
    public List<Notification> getUnreadNotifications(
            @PathVariable Long classroomId) {

        return notificationService
                .getUnreadNotifications(classroomId);
    }

    // Mark notification as read
    @PutMapping("/{notificationId}/read")
    public Notification markAsRead(
            @PathVariable Long notificationId) {

        return notificationService
                .markAsRead(notificationId);
    }

    // Data received from the activity system
    public record NotificationRequest(
            Long classroomId,
            String studentId,
            String activityName,
            int pointsEarned
    ) {}
}