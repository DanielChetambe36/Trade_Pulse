package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.tradepulse.supplier_service.KafkaConfig;
import org.tradepulse.supplier_service.SupplyOrder;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupplyOrderEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;


    public void publishCreated(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderCreatedEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    public void publishConfirmed(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderConfirmedEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    public void publishRejected(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderRejectedEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    public void publishShipped(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderShippedEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    public void publishDelivered(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderDeliveredEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    public void publishCancelled(
            SupplyOrder order
    ) {

        publish(
                new SupplyOrderCancelledEvent(
                        order.getId(),
                        order.getOrderNumber(),
                        order.getSupplierId(),
                        order.getShopId(),
                        order.getProductId(),
                        order.getQuantity()
                )
        );
    }


    private void publish(
            SupplyOrderEvent event
    ) {

        kafkaTemplate.send(
                KafkaConfig.SUPPLY_ORDER_TOPIC,
                event.getOrderId().toString(),
                event
        );

        log.info(
                "Published supply order event: {} for order {}",
                event.getEventType(),
                event.getOrderId()
        );
    }
}
