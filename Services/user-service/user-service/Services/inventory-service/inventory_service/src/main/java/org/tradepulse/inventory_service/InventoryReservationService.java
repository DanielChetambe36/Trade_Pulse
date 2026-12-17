package org.tradepulse.inventory_service;

import org.tradepulse.inventory_service.StockReservation;

import java.util.UUID;

public interface InventoryReservationService {

    StockReservation reserveSupplierStock(
            UUID supplierId,
            UUID productId,
            UUID orderId,
            String orderNumber,
            Integer quantity
    );


    StockReservation confirmReservation(
            UUID reservationId
    );


    StockReservation releaseReservation(
            UUID reservationId
    );


    StockReservation consumeReservation(
            UUID reservationId
    );
}
