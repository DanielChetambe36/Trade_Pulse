package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.FulfillmentGroup;

import java.util.List;
import java.util.UUID;

public interface FulfillmentRepository
        extends JpaRepository<FulfillmentGroup, UUID> {

    List<FulfillmentGroup> findByOrderId(UUID orderId);

    List<FulfillmentGroup> findByShopId(UUID shopId);

}
