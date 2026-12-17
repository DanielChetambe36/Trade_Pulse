package org.tradepulse.notification_service;

import lombok.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradePulseEvent {

    private UUID eventId;

    private String eventType;

    private String aggregateType;

    private UUID aggregateId;

    private UUID userId;

    private Instant occurredAt;

    private String source;

    private Map<String, Object> payload;
}
