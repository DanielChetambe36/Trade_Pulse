package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.courier_service.entity.CourierNotification;
import org.tradepulse.courier_service.enums.NotificationStatus;

import java.util.List;
import java.util.UUID;

public interface CourierNotificationRepository
        extends JpaRepository<CourierNotification, UUID> {

    List<CourierNotification> findByCourierId(UUID courierId);

    List<CourierNotification> findByCourierIdAndStatus(
            UUID courierId,
            NotificationStatus status
    );

}
