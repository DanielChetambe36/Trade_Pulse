package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.ShipmentItem;

import java.util.List;
import java.util.UUID;

public interface ShipmentItemRepository
        extends JpaRepository<ShipmentItem, UUID> {

    List<ShipmentItem> findByShipmentId(UUID shipmentId);

    List<ShipmentItem> findByOrderItemId(UUID orderItemId);

}
