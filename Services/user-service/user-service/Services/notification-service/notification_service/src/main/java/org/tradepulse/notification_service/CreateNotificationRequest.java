package org.tradepulse.notification_service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationType;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateNotificationRequest {

    @NotNull
    private UUID userId;

    @NotBlank
    private String title;

    @NotBlank
    private String message;

    @NotNull
    private NotificationCategory category;

    @NotNull
    private NotificationType type;

    @NotNull
    private DeliveryChannel channel;

    private UUID referenceId;

    private String referenceType;
}
