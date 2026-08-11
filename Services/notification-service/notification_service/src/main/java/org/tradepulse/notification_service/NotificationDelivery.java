package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import org.tradepulse.notificationservice.enums.DeliveryChannel;
import org.tradepulse.notificationservice.enums.DeliveryStatus;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "notification_deliveries",
        indexes = {
                @Index(
                        name = "idx_notification_deliveries_notification",
                        columnList = "notification_id"
                ),
                @Index(
                        name = "idx_notification_deliveries_status",
                        columnList = "status"
                ),
                @Index(
                        name = "idx_notification_deliveries_channel",
                        columnList = "channel"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            name = "notification_id",
            nullable = false
    )
    private UUID notificationId;

    @Column(
            name = "user_id",
            nullable = false
    )
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "channel",
            nullable = false,
            length = 30
    )
    private DeliveryChannel channel;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private DeliveryStatus status =
            DeliveryStatus.PENDING;

    @Column(
            name = "attempt_count",
            nullable = false
    )
    @Builder.Default
    private int attemptCount = 0;

    @Column(
            name = "last_attempt_at"
    )
    private Instant lastAttemptAt;

    @Column(
            name = "delivered_at"
    )
    private Instant deliveredAt;

    @Column(
            name = "failure_reason",
            length = 1000
    )
    private String failureReason;

    @Column(
            name = "created_at",
            nullable = false
    )
    private Instant createdAt;

    @Column(
            name = "updated_at",
            nullable = false
    )
    private Instant updatedAt;

    @Column(
            name = "next_attempt_at"
    )
    private Instant nextAttemptAt;

    @Column(
            name = "max_attempts",
            nullable = false
    )
    @Builder.Default
    private int maxAttempts = 5;

    @PrePersist
    protected void onCreate() {

        Instant now = Instant.now();

        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {

        updatedAt = Instant.now();
    }
}