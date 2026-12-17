package org.tradepulse.order_service;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.tradepulse.order_service.BaseEvent;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent extends BaseEvent {

    private UUID customerId;

    private BigDecimal totalAmount;

}
