package org.tradepulse.notification_service;

import lombok.*;

import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationType;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {

    private UUID id;

    private UUID userId;

    private String title;

    private String message;

    private NotificationCategory category;

    private NotificationType type;

    private DeliveryChannel channel;

    private UUID referenceId;

    private String referenceType;

    private boolean read;

    private Instant readAt;

    private Instant createdAt;

    private Instant updatedAt;
}
