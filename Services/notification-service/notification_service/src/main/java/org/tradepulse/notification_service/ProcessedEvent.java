package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "processed_events",
        indexes = {
                @Index(
                        name = "idx_processed_events_type",
                        columnList = "event_type"
                ),
                @Index(
                        name = "idx_processed_events_processed_at",
                        columnList = "processed_at"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedEvent {

    @Id
    @Column(
            name = "event_id",
            nullable = false,
            updatable = false
    )
    private UUID eventId;

    @Column(
            name = "event_type",
            nullable = false,
            length = 100
    )
    private String eventType;

    @Column(
            name = "source",
            length = 100
    )
    private String source;

    @Column(
            name = "processed_at",
            nullable = false
    )
    private Instant processedAt;
}
