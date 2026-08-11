package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.tradepulse.inventory_service.KafkaConfig;
import org.tradepulse.inventory_service.StockReservation;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class StockEventPublisher {

    private final KafkaTemplate<String, Object>
            kafkaTemplate;


    public void publishReserved(
            StockReservation reservation
    ) {

        StockReservedEvent event =
                new StockReservedEvent(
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

        publish(event);
    }


    public void publishReleased(
            StockReservation reservation
    ) {

        StockReleasedEvent event =
                new StockReleasedEvent(
                        UUID.randomUUID(),
                        StockReleasedEvent.TYPE,
                        Instant.now(),
                        reservation.getId(),
                        reservation.getSupplierId(),
                        reservation.getProductId(),
                        reservation.getOrderId(),
                        reservation.getQuantity()
                );

        publish(event);
    }


    public void publishConsumed(
            StockReservation reservation
    ) {

        StockConsumedEvent event =
                new StockConsumedEvent(
                        UUID.randomUUID(),
                        StockConsumedEvent.TYPE,
                        Instant.now(),
                        reservation.getId(),
                        reservation.getSupplierId(),
                        reservation.getProductId(),
                        reservation.getOrderId(),
                        reservation.getQuantity()
                );

        publish(event);
    }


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

        publish(event);
    }


    private void publish(
            Object event
    ) {

        kafkaTemplate.send(
                KafkaConfig.INVENTORY_STOCK_TOPIC,
                extractKey(event),
                event
        );

        log.info(
                "Published inventory event {}",
                event.getClass().getSimpleName()
        );
    }


    private String extractKey(
            Object event
    ) {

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

        return UUID.randomUUID().toString();
    }
}
