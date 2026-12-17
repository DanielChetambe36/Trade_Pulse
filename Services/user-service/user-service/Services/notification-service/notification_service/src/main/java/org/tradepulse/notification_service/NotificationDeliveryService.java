package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Notification;

public interface NotificationDeliveryService {

    void deliver(
            Notification notification
    );
}
