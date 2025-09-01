package com.HealthCare.System.service;

import com.HealthCare.System.dto.response.NotificationResponse;
import java.util.List;

public interface NotificationService {
    List<NotificationResponse> getUserNotifications(Long userId);
    void markAsRead(Long notificationId);
    long getUnreadCount(Long userId);
}