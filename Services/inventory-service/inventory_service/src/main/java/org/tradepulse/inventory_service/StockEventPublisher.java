
package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockEventPublisher {

    private static final String STOCK_RESERVED_TOPIC =
            "inventory.stock.reserved";

    private static final String STOCK_RELEASED_TOPIC =
            "inventory.stock.released";

    private static final String STOCK_CONSUMED_TOPIC =
            "inventory.stock.consumed";

    private static final String STOCK_RESERVATION_FAILED_TOPIC =
            "inventory.stock.reservation.failed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish stock reservation event.
     */
    public void publishReserved(
            StockReservation reservation,
            UUID shopId
    ) {

        StockReservedEvent event = new StockReservedEvent(
                UUID.randomUUID(),
                StockReservedEvent.TYPE,
                Instant.now(),
                reservation.getId(),
                reservation.getSupplierId(),
                reservation.getProductId(),
                reservation.getOrderId(),
                reservation.getOrderNumber(),
                reservation.getQuantity()
        );

        publish(STOCK_RESERVED_TOPIC, event);
    }

    /**
     * Publish stock release event.
     */
    public void publishReleased(
            StockReservation reservation,
            UUID shopId
    ) {

        StockReleasedEvent event = new StockReleasedEvent(
                UUID.randomUUID(),
                StockReleasedEvent.TYPE,
                Instant.now(),
                reservation.getId(),
                reservation.getSupplierId(),
                reservation.getProductId(),
                reservation.getOrderId(),
                reservation.getQuantity()
        );

        publish(STOCK_RELEASED_TOPIC, event);
    }

    /**
     * Publish stock consumption event.
     */
    public void publishConsumed(
            StockReservation reservation,
            UUID shopId
    ) {

        StockConsumedEvent event = new StockConsumedEvent(
                UUID.randomUUID(),
                StockConsumedEvent.TYPE,
                Instant.now(),
                reservation.getId(),
                reservation.getSupplierId(),
                reservation.getProductId(),
                reservation.getOrderId(),
                reservation.getQuantity()
        );

        publish(STOCK_CONSUMED_TOPIC, event);
    }

    /**
     * Publish stock reservation failure event.
     */
    public void publishReservationFailed(
            UUID supplierId,
            UUID productId,
            UUID orderId,
            String orderNumber,
            Integer quantity,
            String reason
    ) {

        StockReservationFailedEvent event =
                new StockReservationFailedEvent(
                        UUID.randomUUID(),
                        StockReservationFailedEvent.TYPE,
                        Instant.now(),
                        supplierId,
                        productId,
                        orderId,
                        orderNumber,
                        quantity,
                        reason
                );

        publish(STOCK_RESERVATION_FAILED_TOPIC, event);
    }

    /**
     * Publish event to Kafka.
     */
    private void publish(String topic, Object event) {

        String key = extractKey(event);

        kafkaTemplate.send(topic, key, event)
                .whenComplete((result, exception) -> {

                    if (exception != null) {
                        log.error(
                                "Failed to publish event to topic {} with key {}",
                                topic,
                                key,
                                exception
                        );
                        return;
                    }

                    log.info(
                            "Successfully published event to topic {} with key {} and partition {}",
                            topic,
                            key,
                            result.getRecordMetadata().partition()
                    );
                });
    }

    /**
     * Extract order ID as Kafka message key.
     */
    private String extractKey(Object event) {

        if (event instanceof StockReservedEvent e) {
            return e.getOrderId().toString();
        }

        if (event instanceof StockReleasedEvent e) {
            return e.getOrderId().toString();
        }

        if (event instanceof StockConsumedEvent e) {
            return e.getOrderId().toString();
        }

        if (event instanceof StockReservationFailedEvent e) {
            return e.getOrderId().toString();
        }

        throw new IllegalArgumentException(
                "Unsupported inventory event type: "
                        + event.getClass().getName()
        );
    }
}
