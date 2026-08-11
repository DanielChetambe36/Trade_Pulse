package org.tradepulse.notification_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import org.tradepulse.notification_service.CreateNotificationRequest;
import org.tradepulse.notification_service.TradePulseEvent;
import org.tradepulse.notification_service.DeliveryChannel;
import org.tradepulse.notification_service.NotificationCategory;
import org.tradepulse.notification_service.NotificationType;
import org.tradepulse.notification_service.NotificationEventProcessor;
import org.tradepulse.notification_service.NotificationService;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationEventProcessorImpl
        implements NotificationEventProcessor {

    private final NotificationService notificationService;
    private final EventIdempotencyService
            eventIdempotencyService;

    @Transactional
    @Override
    public void process(
            TradePulseEvent event
    ) {

        if (event == null) {
            return;
        }

        if (eventIdempotencyService.alreadyProcessed(event)) {

            log.info(
                    "Ignoring duplicate event: {}",
                    event.getEventId()
            );

            return;
        }

        log.info(
                "Processing TradePulse event: {}",
                event.getEventId(),
                event.getEventType()
        );

        switch (event.getEventType()) {

            case "ORDER_CREATED" ->
                    processOrderCreated(event);

            case "ORDER_CONFIRMED" ->
                    processOrderConfirmed(event);

            case "ORDER_CANCELLED" ->
                    processOrderCancelled(event);

            case "PAYMENT_SUCCESSFUL" ->
                    processPaymentSuccessful(event);

            case "PAYMENT_FAILED" ->
                    processPaymentFailed(event);

            case "STOCK_LOW" ->
                    processStockLow(event);

            case "STOCK_OUT" ->
                    processStockOut(event);

            case "DELIVERY_OUT_FOR_DELIVERY" ->
                    processDeliveryOutForDelivery(event);

            case "DELIVERY_DELIVERED" ->
                    processDeliveryDelivered(event);

            default ->
                    log.debug(
                            "No notification handler for event: {}",
                            event.getEventType()
                    );
        }
        eventIdempotencyService.markProcessed(event);
    }


    private void processOrderCreated(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Order placed",
                "Your order has been successfully placed.",
                NotificationCategory.ORDER
        );
    }


    private void processOrderConfirmed(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Order confirmed",
                "Your order has been confirmed.",
                NotificationCategory.ORDER
        );
    }


    private void processOrderCancelled(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Order cancelled",
                "Your order has been cancelled.",
                NotificationCategory.ORDER
        );
    }


    private void processPaymentSuccessful(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Payment successful",
                "Your payment was successfully processed.",
                NotificationCategory.PAYMENT
        );
    }


    private void processPaymentFailed(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Payment failed",
                "Your payment could not be processed.",
                NotificationCategory.PAYMENT
        );
    }


    private void processStockLow(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Low stock alert",
                "One of your products is running low on stock.",
                NotificationCategory.INVENTORY
        );
    }


    private void processStockOut(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Out of stock",
                "One of your products is out of stock.",
                NotificationCategory.INVENTORY
        );
    }


    private void processDeliveryOutForDelivery(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Out for delivery",
                "Your order is out for delivery.",
                NotificationCategory.DELIVERY
        );
    }


    private void processDeliveryDelivered(
            TradePulseEvent event
    ) {

        createNotification(
                event,
                "Order delivered",
                "Your order has been delivered.",
                NotificationCategory.DELIVERY
        );
    }


    private void createNotification(
            TradePulseEvent event,
            String title,
            String message,
            NotificationCategory category
    ) {

        CreateNotificationRequest request =
                CreateNotificationRequest.builder()
                        .userId(event.getUserId())
                        .title(title)
                        .message(message)
                        .category(category)
                        .type(NotificationType.IN_APP)
                        .channel(DeliveryChannel.IN_APP)
                        .referenceId(event.getAggregateId())
                        .referenceType(event.getAggregateType())
                        .sourceEventId(event.getEventId())
                        .build();

        notificationService.createNotification(
                request
        );
    }
}
