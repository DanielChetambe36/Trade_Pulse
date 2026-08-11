package org.tradepulse.order_service;

import lombok.*;
import org.tradepulse.order_service.FulfillmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FulfillmentGroupResponse {

    private UUID id;

    private UUID shopId;

    private UUID shipmentId;

    private FulfillmentStatus status;

    private LocalDateTime completedAt;

}
