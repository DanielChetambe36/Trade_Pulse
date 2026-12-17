package org.tradepulse.notification_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "notification_preferences",
        indexes = {
                @Index(
                        name = "idx_notification_preferences_user",
                        columnList = "user_id",
                        unique = true
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private UUID userId;

    @Builder.Default
    @Column(
            name = "order_notifications",
            nullable = false
    )
    private boolean orderNotifications = true;

    @Builder.Default
    @Column(
            name = "payment_notifications",
            nullable = false
    )
    private boolean paymentNotifications = true;

    @Builder.Default
    @Column(
            name = "delivery_notifications",
            nullable = false
    )
    private boolean deliveryNotifications = true;

    @Builder.Default
    @Column(
            name = "inventory_notifications",
            nullable = false
    )
    private boolean inventoryNotifications = true;

    @Builder.Default
    @Column(
            name = "promotion_notifications",
            nullable = false
    )
    private boolean promotionNotifications = true;

    @Builder.Default
    @Column(
            name = "billing_notifications",
            nullable = false
    )
    private boolean billingNotifications = true;

    @Builder.Default
    @Column(
            name = "account_notifications",
            nullable = false
    )
    private boolean accountNotifications = true;

    @Builder.Default
    @Column(
            name = "security_notifications",
            nullable = false
    )
    private boolean securityNotifications = true;

    @Builder.Default
    @Column(
            name = "push_enabled",
            nullable = false
    )
    private boolean pushEnabled = true;

    @Builder.Default
    @Column(
            name = "email_enabled",
            nullable = false
    )
    private boolean emailEnabled = true;

    @Builder.Default
    @Column(
            name = "sms_enabled",
            nullable = false
    )
    private boolean smsEnabled = false;

    @Builder.Default
    @Column(
            name = "in_app_enabled",
            nullable = false
    )
    private boolean inAppEnabled = true;

    @Builder.Default
    @Column(
            name = "created_at",
            nullable = false
    )
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
