package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import org.tradepulse.notification_service.NotificationDeliveryWorker;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationDeliveryScheduler {

    private final NotificationDeliveryWorker
            deliveryWorker;


    /**
     * Process newly-created deliveries.
     *
     * Runs every 5 seconds.
     */
    @Scheduled(
            fixedDelayString =
                    "${notification.delivery.pending-delay:5000}"
    )
    public void processPending() {

        try {

            deliveryWorker
                    .processPendingDeliveries();

        } catch (Exception exception) {

            log.error(
                    "Error processing pending notification deliveries",
                    exception
            );
        }
    }


    /**
     * Process failed deliveries that are
     * waiting for retry.
     *
     * Runs every 10 seconds.
     */
    @Scheduled(
            fixedDelayString =
                    "${notification.delivery.retry-delay:10000}"
    )
    public void processRetries() {

        try {

            deliveryWorker
                    .processRetryableDeliveries();

        } catch (Exception exception) {

            log.error(
                    "Error processing retryable notification deliveries",
                    exception
            );
        }
    }
}
