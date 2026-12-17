package org.tradepulse.notification_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.tradepulse.notification_service.NotificationDelivery;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.DeliveryStatus;

import java.time.Instant;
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


    @Query("""
        SELECT d
        FROM NotificationDelivery d
        WHERE
            d.status = :status
            AND
            (
                d.nextAttemptAt IS NULL
                OR
                d.nextAttemptAt <= :now
            )
        ORDER BY d.createdAt ASC
        """)
    List<NotificationDelivery>
    findReadyDeliveries(
            @Param("status")
            DeliveryStatus status,

            @Param("now")
            Instant now
    );


    @Query("""
        SELECT d
        FROM NotificationDelivery d
        WHERE
            d.status = :status
            AND
            d.nextAttemptAt <= :now
        ORDER BY d.nextAttemptAt ASC
        """)
    List<NotificationDelivery>
    findRetryableDeliveries(
            @Param("status")
            DeliveryStatus status,

            @Param("now")
            Instant now
    );
}