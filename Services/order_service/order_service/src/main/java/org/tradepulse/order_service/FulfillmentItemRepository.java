package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.FulfillmentItem;

import java.util.List;
import java.util.UUID;

public interface FulfillmentItemRepository
        extends JpaRepository<FulfillmentItem, UUID> {

    List<FulfillmentItem> findByFulfillmentGroupId(UUID fulfillmentGroupId);

    List<FulfillmentItem> findByOrderItemId(UUID orderItemId);

}
