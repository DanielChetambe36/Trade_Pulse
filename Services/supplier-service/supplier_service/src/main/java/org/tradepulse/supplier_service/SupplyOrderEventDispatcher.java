package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.tradepulse.supplier_service.config.KafkaConfig;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupplyOrderEventDispatcher {

    private final KafkaTemplate<String, Object> kafkaTemplate;


    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT
    )
    public void handle(
            SupplyOrderApplicationEvent event
    ) {

        SupplyOrderEvent kafkaEvent =
                createKafkaEvent(
                        event
                );

        kafkaTemplate.send(
                KafkaConfig.SUPPLY_ORDER_TOPIC,
                kafkaEvent.getOrderId().toString(),
                kafkaEvent
        );

        log.info(
                "Published {} for supply order {}",
                kafkaEvent.getEventType(),
                kafkaEvent.getOrderId()
        );
    }


    private SupplyOrderEvent createKafkaEvent(
            SupplyOrderApplicationEvent event
    ) {

        var order = event.getOrder();

        return switch (event.getType()) {

            case CREATED ->
                    new SupplyOrderCreatedEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );

            case CONFIRMED ->
                    new SupplyOrderConfirmedEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );

            case REJECTED ->
                    new SupplyOrderRejectedEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );

            case SHIPPED ->
                    new SupplyOrderShippedEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );

            case DELIVERED ->
                    new SupplyOrderDeliveredEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );

            case CANCELLED ->
                    new SupplyOrderCancelledEvent(
                            order.getId(),
                            order.getOrderNumber(),
                            order.getSupplierId(),
                            order.getShopId(),
                            order.getProductId(),
                            order.getQuantity()
                    );
        };
    }
}
