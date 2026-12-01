package com.example.educational_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.educational_backend.model.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    // Retrieve all notifications, newest first
    List<Notification>
        findByClassroomIdOrderByCreatedAtDesc(
            Long classroomId);

    // Retrieve unread notifications
    List<Notification>
        findByClassroomIdAndReadStatusFalseOrderByCreatedAtDesc(
            Long classroomId);
}
