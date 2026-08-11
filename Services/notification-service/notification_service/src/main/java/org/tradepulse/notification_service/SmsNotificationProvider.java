package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Notification;

import java.util.UUID;

public interface SmsNotificationProvider {

    void send(
            Notification notification,
            UUID userId
    );
}
