package org.tradepulse.notification_service;

import org.tradepulse.notification_service.CreateNotificationRequest;
import org.tradepulse.notification_service.NotificationResponse;
import org.tradepulse.notification_service.NotificationStatisticsResponse;
import org.tradepulse.notification_service.NotificationCategory;

import java.util.List;
import java.util.UUID;

public interface NotificationService {

    List<NotificationResponse> getNotifications(
            UUID userId
    );

    List<NotificationResponse> getUnreadNotifications(
            UUID userId
    );

    NotificationResponse getNotificationById(
            UUID userId,
            UUID notificationId
    );

    void markAsRead(
            UUID userId,
            UUID notificationId
    );

    void markAllAsRead(
            UUID userId
    );

    void deleteNotification(
            UUID userId,
            UUID notificationId
    );

    void deleteAllNotifications(
            UUID userId
    );

    List<NotificationResponse> getNotificationsByCategory(
            UUID userId,
            NotificationCategory category
    );

    List<NotificationResponse> searchNotifications(
            UUID userId,
            String query
    );

    NotificationStatisticsResponse getStatistics(
            UUID userId
    );

    NotificationResponse createNotification(
            CreateNotificationRequest request
    );
}
