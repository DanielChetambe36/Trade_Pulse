package org.tradepulse.order_service;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.tradepulse.order_service.BaseEvent;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCancelledEvent extends BaseEvent {

    private String reason;

}
