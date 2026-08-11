package org.tradepulse.order_service;

import lombok.*;
import org.tradepulse.order_service.OrderEventType;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimelineEventResponse {

    private OrderEventType eventType;

    private String description;

    private LocalDateTime occurredAt;

}
