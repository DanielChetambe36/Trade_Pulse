package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.inventory_service.Inventory;
import org.tradepulse.inventory_service.StockReservation;
import org.tradepulse.inventory_service.InsufficientStockException;
import org.tradepulse.inventory_service.InventoryNotFoundException;
import org.tradepulse.inventory_service.InventoryRepository;
import org.tradepulse.inventory_service.StockReservationRepository;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryReservationServiceImpl
        implements InventoryReservationService {

    private final InventoryRepository inventoryRepository;

    private final StockReservationRepository reservationRepository;

    @Override
    @Transactional
    public StockReservation confirmReservation(
            UUID reservationId
    ) {

        StockReservation reservation =
                getReservation(
                        reservationId
                );

        if (
                reservation.getStatus()
                        == StockReservation.ReservationStatus.RELEASED
                        ||
                        reservation.getStatus()
                                == StockReservation.ReservationStatus.CONSUMED
        ) {

            throw new IllegalStateException(
                    "Reservation cannot be confirmed in status "
                            + reservation.getStatus()
            );
        }

        if (
                reservation.getStatus()
                        == StockReservation.ReservationStatus.CONFIRMED
        ) {

            return reservation;
        }

        reservation.setStatus(
                StockReservation.ReservationStatus.CONFIRMED
        );

        reservation.setConfirmedAt(
                Instant.now()
        );

        return reservationRepository.save(
                reservation
        );
    }

    @Override
    @Transactional
    public StockReservation releaseReservation(
            UUID reservationId
    ) {

        StockReservation reservation =
                getReservation(
                        reservationId
                );

        if (
                reservation.getStatus()
                        == StockReservation.ReservationStatus.RELEASED
        ) {

            return reservation;
        }

        if (
                reservation.getStatus()
                        == StockReservation.ReservationStatus.CONSUMED
        ) {

            throw new IllegalStateException(
                    "Consumed reservation cannot be released"
            );
        }


        Inventory inventory =
                inventoryRepository
                        .findBySupplierIdAndProductId(
                                reservation.getSupplierId(),
                                reservation.getProductId()
                        )
                        .orElseThrow(
                                () ->
                                        new InventoryNotFoundException(
                                                "Supplier inventory not found"
                                        )
                        );


        int newReservedQuantity =
                inventory.getReservedQuantity()
                        - reservation.getQuantity();


        inventory.setReservedQuantity(
                Math.max(
                        newReservedQuantity,
                        0
                )
        );

        inventoryRepository.save(
                inventory
        );


        reservation.setStatus(
                StockReservation.ReservationStatus.RELEASED
        );

        reservation.setReleasedAt(
                Instant.now()
        );

        return reservationRepository.save(
                reservation
        );
    }

    @Override
    @Transactional
    public StockReservation consumeReservation(
            UUID reservationId
    ) {

        StockReservation reservation =
                getReservation(
                        reservationId
                );

        if (
                reservation.getStatus()
                        == StockReservation.ReservationStatus.CONSUMED
        ) {

            return reservation;
        }

        if (
                reservation.getStatus()
                        != StockReservation.ReservationStatus.CONFIRMED
        ) {

            throw new IllegalStateException(
                    "Only confirmed reservations can be consumed"
            );
        }


        Inventory inventory =
                inventoryRepository
                        .findBySupplierIdAndProductId(
                                reservation.getSupplierId(),
                                reservation.getProductId()
                        )
                        .orElseThrow(
                                () ->
                                        new InventoryNotFoundException(
                                                "Supplier inventory not found"
                                        )
                        );


        /*
         * Remove from physical supplier stock.
         */
        inventory.setQuantity(
                inventory.getQuantity()
                        - reservation.getQuantity()
        );


        /*
         * Remove from reserved stock.
         */
        inventory.setReservedQuantity(
                Math.max(
                        inventory.getReservedQuantity()
                                - reservation.getQuantity(),
                        0
                )
        );


        inventoryRepository.save(
                inventory
        );


        reservation.setStatus(
                StockReservation.ReservationStatus.CONSUMED
        );

        reservation.setConsumedAt(
                Instant.now()
        );

        return reservationRepository.save(
                reservation
        );
    }

    private StockReservation getReservation(
            UUID reservationId
    ) {

        return reservationRepository
                .findById(
                        reservationId
                )
                .orElseThrow(
                        () ->
                                new IllegalArgumentException(
                                        "Stock reservation not found: "
                                                + reservationId
                                )
                );
    }
    /*
     * ==========================================================
     * RESERVE SUPPLIER STOCK
     * ==========================================================
     */

    @Override
    @Transactional
    public StockReservation reserveSupplierStock(
            UUID supplierId,
            UUID productId,
            UUID orderId,
            String orderNumber,
            Integer quantity
    ) {

        /*
         * ------------------------------------------------------
         * IDEMPOTENCY
         * ------------------------------------------------------
         */

        var existing =
                reservationRepository
                        .findByOrderId(
                                orderId
                        );

        if (existing.isPresent()) {

            return existing.get();
        }


        /*
         * ------------------------------------------------------
         * FIND SUPPLIER INVENTORY
         * ------------------------------------------------------
         */

        Inventory inventory =
                inventoryRepository
                        .findBySupplierIdAndProductId(
                                supplierId,
                                productId
                        )
                        .orElseThrow(
                                () ->
                                        new InventoryNotFoundException(
                                                "Supplier inventory not found"
                                        )
                        );


        /*
         * ------------------------------------------------------
         * VALIDATE QUANTITY
         * ------------------------------------------------------
         */

        if (quantity == null || quantity <= 0) {

            throw new IllegalArgumentException(

                    /*
                     * ------------------------------------------------------
                     * AVAILABLE STOCK
                     * ------------------------------------------------------
                     */

            int availableQuantity =
                    inventory.getQuantity()
                            - inventory.getReservedQuantity();

            if (availableQuantity < quantity) {

                throw new InsufficientStockException(
                        "Insufficient supplier stock. "
                                + "Available: "
                                + availableQuantity
                                + ", requested: "
                                + quantity
                );
            }


            /*
             * ------------------------------------------------------
             * RESERVE STOCK
             * ------------------------------------------------------
             */

            inventory.setReservedQuantity(
                    inventory.getReservedQuantity()
                            + quantity
            );

            inventoryRepository.save(
                    inventory
            );


            /*
             * ------------------------------------------------------
             * CREATE RESERVATION
             * ------------------------------------------------------
             */

            StockReservation reservation =
                    StockReservation.builder()
                            .supplierId(
                                    supplierId
                            )
                            .productId(
                                    productId
                            )
                            .orderId(
                                    orderId
                            )
                            .orderNumber(
                                    orderNumber
                            )
                            .quantity(
                                    quantity
                            )
                            .status(
                                    StockReservation.ReservationStatus.RESERVED
                            )
                            .reservedAt(
                                    Instant.now()
                            )
                            .build();

            return reservationRepository.save(
                    reservation
            );
        }