package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.NotificationDelivery;
import org.tradepulse.notification_service.NotificationPreference;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationDeliveryRepository;
import org.tradepulse.notification_service.NotificationPreferenceRepository;
import org.tradepulse.notification_service.NotificationDeliveryCreationService;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationDeliveryCreationServiceImpl
        implements NotificationDeliveryCreationService {

    private final NotificationDeliveryRepository
            deliveryRepository;

    private final NotificationPreferenceRepository
            preferenceRepository;


    @Override
    @Transactional
    public void createDeliveries(
            Notification notification
    ) {

        NotificationPreference preference =
                preferenceRepository
                        .findByUserId(
                                notification.getUserId()
                        )
                        .orElseGet(() ->
                                createDefaultPreference(
                                        notification
                                                .getUserId()
                                )
                        );


        NotificationCategory category =
                notification.getCategory();


        /*
         * In-app
         */
        if (preference.isInAppEnabled()
                && categoryEnabled(
                preference,
                category
        )) {

            createDelivery(
                    notification,
                    DeliveryChannel.IN_APP
            );
        }


        /*
         * Push
         */
        if (preference.isPushEnabled()
                && categoryEnabled(
                preference,
                category
        )) {

            createDelivery(
                    notification,
                    DeliveryChannel.PUSH
            );
        }


        /*
         * Email
         */
        if (preference.isEmailEnabled()
                && categoryEnabled(
                preference,
                category
        )) {

            createDelivery(
                    notification,
                    DeliveryChannel.EMAIL
            );
        }


        /*
         * SMS
         */
        if (preference.isSmsEnabled()
                && categoryEnabled(
                preference,
                category
        )) {

            createDelivery(
                    notification,
                    DeliveryChannel.SMS
            );
        }
    }


    private void createDelivery(
            Notification notification,
            DeliveryChannel channel
    ) {

        /*
         * Idempotency protection.
         */
        if (
                deliveryRepository
                        .existsByNotificationIdAndChannel(
                                notification.getId(),
                                channel
                        )
        ) {

            return;
        }


        NotificationDelivery delivery =
                NotificationDelivery
                        .builder()
                        .notificationId(
                                notification.getId()
                        )
                        .userId(
                                notification.getUserId()
                        )
                        .channel(channel)
                        .status(
                                org.tradepulse
                                        .notificationservice
                                        .enums
                                        .DeliveryStatus
                                        .PENDING
                        )
                        .attemptCount(0)
                        .maxAttempts(5)
                        .build();


        deliveryRepository.save(
                delivery
        );


        log.debug(
                "Created {} delivery for notification {}",
                channel,
                notification.getId()
        );
    }


    private boolean categoryEnabled(
            NotificationPreference preference,
            NotificationCategory category
    ) {

        if (category == null) {
            return true;
        }

        return switch (category) {

            case ORDER ->
                    preference.isOrderNotifications();

            case PAYMENT ->
                    preference.isPaymentNotifications();

            case INVENTORY ->
                    preference.isInventoryNotifications();

            case PROMOTION ->
                    preference.isPromotionNotifications();

            case DELIVERY ->
                    preference.isDeliveryNotifications();

            case BILLING ->
                    preference.isBillingNotifications();

            case SECURITY ->
                    preference.isSecurityNotifications();

            default -> true;
        };
    }


    private NotificationPreference
    createDefaultPreference(
            java.util.UUID userId
    ) {

        NotificationPreference preference =
                NotificationPreference
                        .builder()
                        .userId(userId)
                        .build();

        return preferenceRepository.save(
                preference
        );
    }
}
