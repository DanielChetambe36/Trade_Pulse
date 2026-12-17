package org.tradepulse.notification_service;

import org.springframework.data.jpa.repository.JpaRepository;

import org.tradepulse.notification_service.NotificationDelivery;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.DeliveryStatus;

import java.util.List;
import java.util.UUID;

public interface NotificationDeliveryRepository
        extends JpaRepository<
        NotificationDelivery,
        UUID
        > {

    List<NotificationDelivery>
    findByStatus(
            DeliveryStatus status
    );

    List<NotificationDelivery>
    findByNotificationId(
            UUID notificationId
    );

    boolean existsByNotificationIdAndChannel(
            UUID notificationId,
            DeliveryChannel channel
    );
}