package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.tradepulse.inventory_service.StockReservation;
import org.tradepulse.inventory_service.InventoryReservationService;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupplyOrderEventListener {

    private final InventoryReservationService
            reservationService;

    private final StockEventPublisher
            stockEventPublisher;


    @KafkaListener(
            topics = "tradepulse.supplier.supply-orders",
            groupId = "inventory-service"
    )
    public void handleSupplyOrderEvent(
            SupplyOrderEvent event
    ) {

        log.info(
                "Received supply order event {} for order {}",
                event.getEventType(),
                event.getOrderId()
        );

        switch (event.getEventType()) {

            case "SUPPLY_ORDER_CREATED" ->
                    handleCreated(event);

            case "SUPPLY_ORDER_CONFIRMED" ->
                    handleConfirmed(event);

            case "SUPPLY_ORDER_REJECTED" ->
                    handleRejected(event);

            case "SUPPLY_ORDER_SHIPPED" ->
                    handleShipped(event);

            case "SUPPLY_ORDER_CANCELLED" ->
                    handleCancelled(event);

            case "SUPPLY_ORDER_DELIVERED" ->
                    handleDelivered(event);

            default ->
                    log.warn(
                            "Unknown supply order event: {}",
                            event.getEventType()
                    );
        }
    }

    private void handleCreated(
            SupplyOrderEvent event
    ) {

        try {

            StockReservation reservation =
                    reservationService
                            .reserveSupplierStock(
                                    event.getSupplierId(),
                                    event.getProductId(),
                                    event.getOrderId(),
                                    event.getOrderNumber(),
                                    event.getQuantity()
                            );

            stockEventPublisher.publishReserved(
                    reservation
            );

        } catch (Exception exception) {

            log.error(
                    "Unable to reserve supplier stock for order {}",
                    event.getOrderId(),
                    exception
            );

            stockEventPublisher
                    .publishReservationFailed(
                            event.getSupplierId(),
                            event.getProductId(),
                            event.getOrderId(),
                            event.getOrderNumber(),
                            event.getQuantity(),
                            exception.getMessage()
                    );
        }
    }

    private void handleConfirmed(
            SupplyOrderEvent event
    ) {

        /*
         * Confirmation is intentionally lightweight.
         *
         * The reservation already exists because the
         * SUPPLY_ORDER_CREATED event was processed first.
         */
        log.info(
                "Supply order {} confirmed",
                event.getOrderId()
        );
    }

    private void handleRejected(
            SupplyOrderEvent event
    ) {

        try {

            reservationService
                    .findByOrderId(
                            event.getOrderId()
                    )
                    .ifPresent(
                            reservation -> {

                                StockReservation released =
                                        reservationService
                                                .releaseReservation(
                                                        reservation.getId()
                                                );

                                stockEventPublisher
                                        .publishReleased(
                                                released
                                        );
                            }
                    );

        } catch (Exception exception) {

            log.error(
                    "Unable to release stock for rejected order {}",
                    event.getOrderId(),
                    exception
            );

            throw exception;
        }
    }

    private void handleCancelled(
            SupplyOrderEvent event
    ) {

        reservationService
                .findByOrderId(
                        event.getOrderId()
                )
                .ifPresent(
                        reservation -> {

                            if (
                                    reservation.getStatus()
                                            != StockReservation
                                            .ReservationStatus.CONSUMED
                            ) {

                                StockReservation released =
                                        reservationService
                                                .releaseReservation(
                                                        reservation.getId()
                                                );

                                stockEventPublisher
                                        .publishReleased(
                                                released
                                        );
                            }
                        }
                );
    }

    private void handleShipped(
            SupplyOrderEvent event
    ) {

        reservationService
                .findByOrderId(
                        event.getOrderId()
                )
                .ifPresent(
                        reservation -> {

                            StockReservation consumed =
                                    reservationService
                                            .consumeReservation(
                                                    reservation.getId()
                                            );

                            stockEventPublisher
                                    .publishConsumed(
                                            consumed
                                    );
                        }
                );
    }

    private void handleDelivered(
            SupplyOrderEvent event
    ) {

        log.info(
                "Supply order {} delivered to shop {}",
                event.getOrderId(),
                event.getShopId()
        );
    }