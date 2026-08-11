package org.tradepulse.notification_service;

import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnnouncementResponse {

    private UUID id;

    private String title;

    private String message;

    private boolean active;

    private Instant startsAt;

    private Instant endsAt;

    private Instant createdAt;

    private Instant updatedAt;
}
