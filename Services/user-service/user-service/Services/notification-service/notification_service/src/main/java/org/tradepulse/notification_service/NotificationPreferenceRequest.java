package org.tradepulse.notification_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationPreferencesRequest {

    @NotNull
    private Boolean orderNotifications;

    @NotNull
    private Boolean paymentNotifications;

    @NotNull
    private Boolean deliveryNotifications;

    @NotNull
    private Boolean inventoryNotifications;

    @NotNull
    private Boolean promotionNotifications;

    @NotNull
    private Boolean billingNotifications;

    @NotNull
    private Boolean accountNotifications;

    @NotNull
    private Boolean securityNotifications;

    @NotNull
    private Boolean pushEnabled;

    @NotNull
    private Boolean emailEnabled;

    @NotNull
    private Boolean smsEnabled;

    @NotNull
    private Boolean inAppEnabled;
}
