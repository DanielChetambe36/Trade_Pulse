package org.tradepulse.notification_service;

public interface PushNotificationProvider {

    void send(
            Notification notification,
            NotificationDevice device
    );
}
