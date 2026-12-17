package org.tradepulse.order_service;

import org.tradepulse.order_service.FulfillmentStatusRequest;
import org.tradepulse.order_service.FulfillmentGroupResponse;

import java.util.List;
import java.util.UUID;

public interface FulfillmentService {

    List<FulfillmentGroupResponse> getFulfillmentGroups(
            UUID orderId
    );

    void updateStatus(
            UUID orderId,
            UUID fulfillmentGroupId,
            FulfillmentStatusRequest request
    );

}
