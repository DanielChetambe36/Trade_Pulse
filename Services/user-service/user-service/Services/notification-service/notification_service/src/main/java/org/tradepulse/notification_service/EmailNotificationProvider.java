package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Notification;

import java.util.UUID;

public interface EmailNotificationProvider {

    void send(
            Notification notification,
            UUID userId
    );
}
