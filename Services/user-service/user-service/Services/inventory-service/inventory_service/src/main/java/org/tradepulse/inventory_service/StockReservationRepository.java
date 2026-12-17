package org.tradepulse.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.inventory_service.StockReservation;

import java.util.Optional;
import java.util.UUID;

public interface StockReservationRepository
        extends JpaRepository<StockReservation, UUID> {

    Optional<StockReservation>
    findByOrderId(
            UUID orderId
    );


    boolean existsByOrderId(
            UUID orderId
    );


    Optional<StockReservation>
    findByOrderIdAndStatus(
            UUID orderId,
            StockReservation.ReservationStatus status
    );
}
