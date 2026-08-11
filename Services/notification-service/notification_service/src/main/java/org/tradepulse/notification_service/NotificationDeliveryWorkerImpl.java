package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.tradepulse.notification_service.Notification;
import org.tradepulse.notification_service.NotificationDelivery;
import org.tradepulse.notification_service.NotificationDevice;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.DeliveryStatus;
import org.tradepulse.notification_service.EmailNotificationProvider;
import org.tradepulse.notification_service.PushNotificationProvider;
import org.tradepulse.notification_service.SmsNotificationProvider;
import org.tradepulse.notification_service.NotificationDeliveryRepository;
import org.tradepulse.notification_service.NotificationDeviceRepository;
import org.tradepulse.notification_service.NotificationRepository;
import org.tradepulse.notification_service.NotificationDeliveryWorker;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationDeliveryWorkerImpl
        implements NotificationDeliveryWorker {

    private final NotificationDeliveryRepository
            deliveryRepository;

    private final NotificationRepository
            notificationRepository;

    private final NotificationDeviceRepository
            deviceRepository;

    private final PushNotificationProvider
            pushProvider;

    private final EmailNotificationProvider
            emailProvider;

    private final SmsNotificationProvider
            smsProvider;


    @Override
    @Transactional
    public void processPendingDeliveries() {

        List<NotificationDelivery> deliveries =
                deliveryRepository.findReadyDeliveries(
                        DeliveryStatus.PENDING,
                        Instant.now()
                );

        for (NotificationDelivery delivery :
                deliveries) {

            processDelivery(delivery);
        }
    }


    @Override
    @Transactional
    public void processRetryableDeliveries() {

        List<NotificationDelivery> deliveries =
                deliveryRepository.findRetryableDeliveries(
                        DeliveryStatus.RETRYING,
                        Instant.now()
                );

        for (NotificationDelivery delivery :
                deliveries) {

            processDelivery(delivery);
        }
    }


    private void processDelivery(
            NotificationDelivery delivery
    ) {

        try {

            delivery.setStatus(
                    DeliveryStatus.PROCESSING
            );

            delivery.setLastAttemptAt(
                    Instant.now()
            );

            delivery.setAttemptCount(
                    delivery.getAttemptCount() + 1
            );

            deliveryRepository.save(delivery);


            Notification notification =
                    notificationRepository
                            .findById(
                                    delivery.getNotificationId()
                            )
                            .orElseThrow(() ->
                                    new IllegalStateException(
                                            "Notification not found: "
                                                    + delivery
                                                    .getNotificationId()
                                    )
                            );


            send(
                    delivery,
                    notification
            );


            delivery.setStatus(
                    DeliveryStatus.SENT
            );

            delivery.setDeliveredAt(
                    Instant.now()
            );

            delivery.setFailureReason(null);

            deliveryRepository.save(delivery);


            log.info(
                    "Notification delivery succeeded: {}",
                    delivery.getId()
            );

        } catch (Exception exception) {

            handleFailure(
                    delivery,
                    exception
            );
        }
    }


    private void send(
            NotificationDelivery delivery,
            Notification notification
    ) {

        DeliveryChannel channel =
                delivery.getChannel();

        switch (channel) {

            case PUSH ->
                    sendPush(
                            notification
                    );

            case EMAIL ->
                    emailProvider.send(
                            notification,
                            delivery.getUserId()
                    );

            case SMS ->
                    smsProvider.send(
                            notification,
                            delivery.getUserId()
                    );

            case IN_APP ->
                    log.debug(
                            "In-app notification already persisted: {}",
                            notification.getId()
                    );

            default ->
                    throw new IllegalStateException(
                            "Unsupported delivery channel: "
                                    + channel
                    );
        }
    }


    private void sendPush(
            Notification notification
    ) {

        List<NotificationDevice> devices =
                deviceRepository
                        .findByUserIdAndActiveTrue(
                                notification.getUserId()
                        );

        if (devices.isEmpty()) {

            log.debug(
                    "No active devices for user {}",
                    notification.getUserId()
            );

            return;
        }

        for (NotificationDevice device :
                devices) {

            pushProvider.send(
                    notification,
                    device
            );
        }
    }


    private void handleFailure(
            NotificationDelivery delivery,
            Exception exception
    ) {

        String reason =
                exception.getMessage();

        if (reason == null ||
                reason.isBlank()) {

            reason =
                    exception.getClass()
                            .getSimpleName();
        }

        delivery.setFailureReason(
                truncate(reason)
        );


        if (delivery.getAttemptCount()
                >= delivery.getMaxAttempts()) {

            delivery.setStatus(
                    DeliveryStatus.FAILED
            );

            deliveryRepository.save(delivery);

            log.error(
                    "Notification delivery permanently failed: {}",
                    delivery.getId(),
                    exception
            );

            return;
        }


        delivery.setStatus(
                DeliveryStatus.RETRYING
        );

        delivery.setNextAttemptAt(
                calculateNextAttempt(
                        delivery.getAttemptCount()
                )
        );

        deliveryRepository.save(delivery);


        log.warn(
                "Notification delivery scheduled for retry: {}",
                delivery.getId(),
                exception
        );
    }


    private Instant calculateNextAttempt(
            int attempt
    ) {

        /*
         * Exponential backoff:
         *
         * attempt 1 → 30 seconds
         * attempt 2 → 60 seconds
         * attempt 3 → 120 seconds
         * attempt 4 → 240 seconds
         */
        long delay =
                30L * (1L << Math.max(
                        0,
                        attempt - 1
                ));

        return Instant.now()
                .plus(
                        delay,
                        ChronoUnit.SECONDS
                );
    }


    private String truncate(
            String value
    ) {

        if (value.length() <= 1000) {
            return value;
        }

        return value.substring(
                0,
                1000
        );
    }
}
