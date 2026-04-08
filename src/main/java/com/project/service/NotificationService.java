package com.project.service;

import java.util.List;
import com.project.dto.NotificationResponseDto;

public interface NotificationService {

    void createNotification(Long userId, String message);

    List<NotificationResponseDto> getUserNotifications(Long userId);

    void markAsRead(Long id);

    void deleteNotification(Long id);
}