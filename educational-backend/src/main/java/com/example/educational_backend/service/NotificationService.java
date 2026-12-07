package com.example.educational_backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.educational_backend.model.Notification;
import com.example.educational_backend.model.Student;
import com.example.educational_backend.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final StudentService studentService;

    // Constructor injection
    public NotificationService(
            NotificationRepository notificationRepository,
            StudentService studentService) {

        this.notificationRepository = notificationRepository;
        this.studentService = studentService;
    }

    // Update student score and create notification
    @Transactional
    public Notification createNotification(
            Long classroomId,
            String studentId,
            String activityName,
            int pointsEarned) {

        // Validate activity name
        if (activityName == null || activityName.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Activity name is required");
        }

        // Update the student's cumulative score
        Student student;

        try {
            student = studentService.updateScore(
                    classroomId,
                    studentId,
                    activityName,
                    pointsEarned);

        } catch (IllegalArgumentException ex) {

            HttpStatus status =
                    ex.getMessage().contains("not found")
                    ? HttpStatus.NOT_FOUND
                    : HttpStatus.BAD_REQUEST;

            throw new ResponseStatusException(
                    status, ex.getMessage());

        } catch (ArithmeticException ex) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Score exceeds the maximum allowed value");
        }

        // Create notification
        Notification notification = new Notification(
                student, activityName, pointsEarned);

        // Save notification
        return notificationRepository.save(notification);
    }

    // Retrieve all classroom notifications
    public List<Notification> getNotifications(
            Long classroomId) {

        return notificationRepository
                .findByClassroomIdOrderByCreatedAtDesc(
                        classroomId);
    }

    // Retrieve unread notifications
    public List<Notification> getUnreadNotifications(
            Long classroomId) {

        return notificationRepository
                .findByClassroomIdAndReadStatusFalseOrderByCreatedAtDesc(
                        classroomId);
    }

    // Mark a notification as read
    public Notification markAsRead(Long notificationId) {

        Notification notification = notificationRepository
                .findById(notificationId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Notification not found"));

        notification.setReadStatus(true);

        return notificationRepository.save(notification);
    }
}