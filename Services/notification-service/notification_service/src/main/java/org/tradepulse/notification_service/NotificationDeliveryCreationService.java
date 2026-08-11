package org.tradepulse.notification_service;

import org.tradepulse.notification_service.Notification;

public interface NotificationDeliveryCreationService {

    void createDeliveries(
            Notification notification
    );
}
