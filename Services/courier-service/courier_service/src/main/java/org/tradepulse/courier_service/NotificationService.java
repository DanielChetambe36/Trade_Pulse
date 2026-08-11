package org.tradepulse.courier_service;

import org.tradepulse.courier_service.dto.notification.NotificationResponse;

import java.util.List;
import java.util.UUID;

public interface NotificationService {

    List<NotificationResponse> getNotifications();

    List<NotificationResponse> getUnread();

    void markAsRead(UUID notificationId);

    void markAllRead();

    void delete(UUID notificationId);

}
