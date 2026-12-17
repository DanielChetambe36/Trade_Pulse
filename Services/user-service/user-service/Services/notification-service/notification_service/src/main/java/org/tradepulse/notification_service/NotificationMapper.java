package org.tradepulse.notification_service;

import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationResponse toResponse(
            Notification notification
    ) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .userId(notification.getUserId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .category(notification.getCategory())
                .type(notification.getType())
                .channel(notification.getChannel())
                .referenceId(notification.getReferenceId())
                .referenceType(notification.getReferenceType())
                .read(notification.isRead())
                .readAt(notification.getReadAt())
                .createdAt(notification.getCreatedAt())
                .updatedAt(notification.getUpdatedAt())
                .build();
    }


    public NotificationPreferencesResponse toResponse(
            NotificationPreference preference
    ) {

        return NotificationPreferencesResponse.builder()
                .id(preference.getId())
                .userId(preference.getUserId())
                .orderNotifications(
                        preference.isOrderNotifications()
                )
                .paymentNotifications(
                        preference.isPaymentNotifications()
                )
                .deliveryNotifications(
                        preference.isDeliveryNotifications()
                )
                .inventoryNotifications(
                        preference.isInventoryNotifications()
                )
                .promotionNotifications(
                        preference.isPromotionNotifications()
                )
                .billingNotifications(
                        preference.isBillingNotifications()
                )
                .accountNotifications(
                        preference.isAccountNotifications()
                )
                .securityNotifications(
                        preference.isSecurityNotifications()
                )
                .pushEnabled(
                        preference.isPushEnabled()
                )
                .emailEnabled(
                        preference.isEmailEnabled()
                )
                .smsEnabled(
                        preference.isSmsEnabled()
                )
                .inAppEnabled(
                        preference.isInAppEnabled()
                )
                .createdAt(preference.getCreatedAt())
                .updatedAt(preference.getUpdatedAt())
                .build();
    }


    public NotificationDeviceResponse toResponse(
            NotificationDevice device
    ) {

        return NotificationDeviceResponse.builder()
                .id(device.getId())
                .userId(device.getUserId())
                .deviceToken(device.getDeviceToken())
                .platform(device.getPlatform())
                .active(device.isActive())
                .createdAt(device.getCreatedAt())
                .updatedAt(device.getUpdatedAt())
                .build();
    }


    public AnnouncementResponse toResponse(
            Announcement announcement
    ) {

        return AnnouncementResponse.builder()
                .id(announcement.getId())
                .title(announcement.getTitle())
                .message(announcement.getMessage())
                .active(announcement.isActive())
                .startsAt(announcement.getStartsAt())
                .endsAt(announcement.getEndsAt())
                .createdAt(announcement.getCreatedAt())
                .updatedAt(announcement.getUpdatedAt())
                .build();
    }


    public ToastNotificationResponse toResponse(
            ToastNotification toast
    ) {

        return ToastNotificationResponse.builder()
                .id(toast.getId())
                .userId(toast.getUserId())
                .title(toast.getTitle())
                .message(toast.getMessage())
                .acknowledged(toast.isAcknowledged())
                .acknowledgedAt(toast.getAcknowledgedAt())
                .createdAt(toast.getCreatedAt())
                .expiresAt(toast.getExpiresAt())
                .build();
    }
}
