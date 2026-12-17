package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "toast_notifications",
        indexes = {

                @Index(
                        name = "idx_toast_notifications_user",
                        columnList = "user_id"
                ),

                @Index(
                        name = "idx_toast_notifications_acknowledged",
                        columnList = "user_id, acknowledged"
                ),

                @Index(
                        name = "idx_toast_notifications_created_at",
                        columnList = "created_at"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ToastNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            name = "user_id",
            nullable = false
    )
    private UUID userId;

    @Column(
            nullable = false,
            length = 150
    )
    private String title;

    @Column(
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String message;

    @Builder.Default
    @Column(
            nullable = false
    )
    private boolean acknowledged = false;

    @Column(name = "acknowledged_at")
    private Instant acknowledgedAt;

    @Builder.Default
    @Column(
            name = "created_at",
            nullable = false
    )
    private Instant createdAt = Instant.now();

    @Column(name = "expires_at")
    private Instant expiresAt;

    public void acknowledge() {
        this.acknowledged = true;
        this.acknowledgedAt = Instant.now();
    }
}
