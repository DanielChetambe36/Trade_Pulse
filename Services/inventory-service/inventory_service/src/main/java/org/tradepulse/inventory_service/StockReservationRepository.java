
package org.tradepulse.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StockReservationRepository
        extends JpaRepository<StockReservation, UUID> {

    Optional<StockReservation> findByOrderIdAndProductId(
            UUID orderId,
            UUID productId
    );

    List<StockReservation> findAllByOrderId(UUID orderId);

    List<StockReservation> findAllBySupplierId(UUID supplierId);
}
