package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationType;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "notifications",
        indexes = {

                @Index(
                        name = "idx_notifications_user",
                        columnList = "user_id"
                ),

                @Index(
                        name = "idx_notifications_user_read",
                        columnList = "user_id, is_read"
                ),

                @Index(
                        name = "idx_notifications_category",
                        columnList = "category"
                ),

                @Index(
                        name = "idx_notifications_created_at",
                        columnList = "created_at"
                ),

                @Index(
                        name = "idx_notifications_reference",
                        columnList = "reference_id"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * ID of the TradePulse user who owns this notification.
     *
     * This is intentionally NOT a JPA relationship because
     * the User entity belongs to user-service.
     */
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

    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 50
    )
    private NotificationCategory category;

    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 80
    )
    private NotificationType type;

    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 30
    )
    private DeliveryChannel channel;

    @Column(
            name = "source_event_id",
            unique = true
    )
    private UUID sourceEventId;

    /**
     * ID of the related object.
     *
     * Examples:
     * order ID
     * payment ID
     * delivery ID
     * promotion ID
     */
    @Column(name = "reference_id")
    private UUID referenceId;

    /**
     * Describes what referenceId represents.
     *
     * Examples:
     * ORDER
     * PAYMENT
     * DELIVERY
     * PROMOTION
     */
    @Column(
            name = "reference_type",
            length = 50
    )
    private String referenceType;

    @Builder.Default
    @Column(
            name = "is_read",
            nullable = false
    )
    private boolean read = false;

    @Column(name = "read_at")
    private Instant readAt;

    @Builder.Default
    @Column(
            nullable = false,
            name = "created_at"
    )
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
