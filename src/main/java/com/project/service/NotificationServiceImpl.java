package com.project.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.NotificationResponseDto;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final List<NotificationResponseDto> notifications = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @Autowired
    private EmailService emailService;

    @Override
    public void createNotification(Long userId, String message) {

        NotificationResponseDto notification = new NotificationResponseDto(
                idGenerator.incrementAndGet(),
                userId,
                "New Notification",
                message,
                "INFO",
                false,
                LocalDateTime.now()
        );

        notifications.add(notification);

        emailService.sendEmail(
                "test@gmail.com",
                notification.getTitle(),
                notification.getMessage()
        );
    }

    @Override
    public List<NotificationResponseDto> getUserNotifications(Long userId) {
        return notifications.stream()
                .filter(n -> n.getUserId().equals(userId))
                .toList();
    }

    @Override
    public void markAsRead(Long id) {
        notifications.stream()
                .filter(n -> n.getId().equals(id))
                .findFirst()
                .ifPresent(n -> n.setRead(true));
    }

    @Override
    public void deleteNotification(Long id) {
        notifications.removeIf(n -> n.getId().equals(id));
    }
}