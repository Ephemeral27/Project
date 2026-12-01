package com.example.educational_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.educational_backend.model.Notification;
import com.example.educational_backend.model.Student;

import com.example.educational_backend.repository.NotificationRepository;
import com.example.educational_backend.repository.StudentRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final StudentRepository studentRepository;

    // Constructor injection
    public NotificationService(
            NotificationRepository notificationRepository,
            StudentRepository studentRepository) {

        this.notificationRepository = notificationRepository;
        this.studentRepository = studentRepository;
    }

    // Create an activity completion notification
    public Notification createNotification(
            Long classroomId,
            String studentId,
            String activityName) {

        // Validate activity name
        if (activityName == null || activityName.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Activity name is required");
        }

        // Find the student
        Student student = studentRepository
            .findByStudentIdAndClassroomId(
                studentId, classroomId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Student not found in this classroom"));

        // Create notification
        Notification notification =
            new Notification(student, activityName);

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