
package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryReservationServiceImpl
        implements InventoryReservationService {

    private final SupplierInventoryRepository supplierInventoryRepository;
    private final StockReservationRepository reservationRepository;

    @Override
    @Transactional
    public StockReservation reserveSupplierStock(
            UUID supplierId,
            UUID productId,
            UUID orderId,
            String orderNumber,
            Integer quantity
    ) {

        // Validate input.
        if (supplierId == null || productId == null || orderId == null) {
            throw new IllegalArgumentException(
                    "Supplier, product and order IDs are required"
            );
        }

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Reservation quantity must be greater than zero"
            );
        }

        // Prevent duplicate reservations for the same order.


// Prevent duplicate reservations for the same order and product.
        var existing = reservationRepository
                .findByOrderIdAndProductId(orderId, productId);

        if (existing.isPresent()) {

            StockReservation reservation = existing.get();

            // Ensure the existing reservation belongs to this request.
            if (!reservation.getSupplierId().equals(supplierId)
                    || !reservation.getQuantity().equals(quantity)) {

                throw new IllegalStateException(
                        "This order already has a reservation with different details"
                );
            }

            if (reservation.getStatus()
                    == StockReservation.ReservationStatus.RELEASED
                    || reservation.getStatus()
                    == StockReservation.ReservationStatus.FAILED) {

                throw new IllegalStateException(
                        "This order product already has a terminated reservation"
                );
            }

            return reservation;
        }



        // Find supplier inventory.
        SupplierInventory inventory = supplierInventoryRepository
                .findBySupplierIdAndProductId(supplierId, productId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Supplier inventory not found"
                        )
                );

        // Calculate available stock.
        int availableQuantity =
                inventory.getQuantity() - inventory.getReservedQuantity();

        if (availableQuantity < quantity) {
            throw new InsufficientStockException(
                    "Insufficient supplier stock. Available: "
                            + availableQuantity
                            + ", requested: " + quantity
            );
        }

        // Reserve supplier stock.
        inventory.setReservedQuantity(
                inventory.getReservedQuantity() + quantity
        );

        supplierInventoryRepository.save(inventory);

        // Create reservation record.
        StockReservation reservation = StockReservation.builder()
                .supplierId(supplierId)
                .productId(productId)
                .orderId(orderId)
                .orderNumber(orderNumber)
                .quantity(quantity)
                .status(StockReservation.ReservationStatus.RESERVED)
                .reservedAt(Instant.now())
                .build();

        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public StockReservation confirmReservation(UUID reservationId) {

        StockReservation reservation = getReservation(reservationId);

        if (reservation.getStatus()
                == StockReservation.ReservationStatus.CONFIRMED) {
            return reservation;
        }

        if (reservation.getStatus()
                != StockReservation.ReservationStatus.RESERVED) {

            throw new IllegalStateException(
                    "Only reserved stock can be confirmed. Current status: "
                            + reservation.getStatus()
            );
        }

        reservation.setStatus(
                StockReservation.ReservationStatus.CONFIRMED
        );

        reservation.setConfirmedAt(Instant.now());

        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public StockReservation releaseReservation(UUID reservationId) {

        StockReservation reservation = getReservation(reservationId);

        if (reservation.getStatus()
                == StockReservation.ReservationStatus.RELEASED) {
            return reservation;
        }

        if (reservation.getStatus()
                != StockReservation.ReservationStatus.RESERVED
                && reservation.getStatus()
                != StockReservation.ReservationStatus.CONFIRMED) {

            throw new IllegalStateException(
                    "Reservation cannot be released in status: "
                            + reservation.getStatus()
            );
        }

        SupplierInventory inventory = getSupplierInventory(reservation);

        int reservedQuantity = inventory.getReservedQuantity();

        if (reservedQuantity < reservation.getQuantity()) {
            throw new IllegalStateException(
                    "Supplier reserved stock is lower than reservation quantity"
            );
        }

        // Return reserved stock to available stock.
        inventory.setReservedQuantity(
                reservedQuantity - reservation.getQuantity()
        );

        supplierInventoryRepository.save(inventory);

        reservation.setStatus(
                StockReservation.ReservationStatus.RELEASED
        );

        reservation.setReleasedAt(Instant.now());

        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public StockReservation consumeReservation(UUID reservationId) {

        StockReservation reservation = getReservation(reservationId);

        if (reservation.getStatus()
                == StockReservation.ReservationStatus.CONSUMED) {
            return reservation;
        }

        if (reservation.getStatus()
                != StockReservation.ReservationStatus.CONFIRMED) {

            throw new IllegalStateException(
                    "Only confirmed reservations can be consumed"
            );
        }

        SupplierInventory inventory = getSupplierInventory(reservation);

        int quantity = reservation.getQuantity();

        if (inventory.getQuantity() < quantity) {
            throw new IllegalStateException(
                    "Supplier physical stock is lower than reservation quantity"
            );
        }

        if (inventory.getReservedQuantity() < quantity) {
            throw new IllegalStateException(
                    "Supplier reserved stock is lower than reservation quantity"
            );
        }

        // Deduct consumed stock from physical supplier stock.
        inventory.setQuantity(
                inventory.getQuantity() - quantity
        );

        // Remove consumed quantity from reserved stock.
        inventory.setReservedQuantity(
                inventory.getReservedQuantity() - quantity
        );

        supplierInventoryRepository.save(inventory);

        reservation.setStatus(
                StockReservation.ReservationStatus.CONSUMED
        );

        reservation.setConsumedAt(Instant.now());

        return reservationRepository.save(reservation);
    }

    private StockReservation getReservation(UUID reservationId) {

        return reservationRepository.findById(reservationId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Stock reservation not found: " + reservationId
                        )
                );
    }

    private SupplierInventory getSupplierInventory(
            StockReservation reservation
    ) {

        return supplierInventoryRepository
                .findBySupplierIdAndProductId(
                        reservation.getSupplierId(),
                        reservation.getProductId()
                )
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Supplier inventory not found"
                        )
                );
    }
}
