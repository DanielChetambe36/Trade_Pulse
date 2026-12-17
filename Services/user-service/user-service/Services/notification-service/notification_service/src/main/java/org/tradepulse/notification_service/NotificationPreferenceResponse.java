package org.tradepulse.notification_service;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationPreferencesResponse {

    private UUID id;

    private UUID userId;

    private boolean orderNotifications;

    private boolean paymentNotifications;

    private boolean deliveryNotifications;

    private boolean inventoryNotifications;

    private boolean promotionNotifications;

    private boolean billingNotifications;

    private boolean accountNotifications;

    private boolean securityNotifications;

    private boolean pushEnabled;

    private boolean emailEnabled;

    private boolean smsEnabled;

    private boolean inAppEnabled;

    private Instant createdAt;

    private Instant updatedAt;
}
