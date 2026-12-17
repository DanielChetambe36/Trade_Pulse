package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "notification_devices",
        indexes = {
                @Index(
                        name = "idx_notification_devices_user",
                        columnList = "user_id"
                ),
                @Index(
                        name = "idx_notification_devices_active",
                        columnList = "active"
                ),
                @Index(
                        name = "idx_notification_devices_user_active",
                        columnList = "user_id, active"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDevice {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            name = "user_id",
            nullable = false
    )
    private UUID userId;

    @Column(
            name = "device_token",
            nullable = false,
            unique = true,
            length = 1000
    )
    private String deviceToken;

    @Column(
            name = "platform",
            nullable = false,
            length = 30
    )
    private String platform;

    @Column(
            name = "device_name",
            length = 255
    )
    private String deviceName;

    @Column(
            name = "active",
            nullable = false
    )
    @Builder.Default
    private boolean active = true;

    @Column(
            name = "last_seen_at"
    )
    private Instant lastSeenAt;

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private Instant createdAt;

    @Column(
            name = "updated_at",
            nullable = false
    )
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {

        Instant now = Instant.now();

        createdAt = now;
        updatedAt = now;

        if (lastSeenAt == null) {
            lastSeenAt = now;
        }
    }

    @PreUpdate
    protected void onUpdate() {

        updatedAt = Instant.now();
    }
}