package org.tradepulse.notification_service;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ToastNotificationResponse {

    private UUID id;

    private UUID userId;

    private String title;

    private String message;

    private boolean acknowledged;

    private Instant acknowledgedAt;

    private Instant createdAt;

    private Instant expiresAt;
}
