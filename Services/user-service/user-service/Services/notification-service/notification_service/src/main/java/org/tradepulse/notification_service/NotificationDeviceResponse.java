package org.tradepulse.notification_service;

import lombok.*;

import org.tradepulse.notificationservice.enums.DevicePlatform;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationDeviceResponse {

    private UUID id;

    private UUID userId;

    private String deviceToken;

    private DevicePlatform platform;

    private boolean active;

    private Instant createdAt;

    private Instant updatedAt;
}
