package org.tradepulse.order_service;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.tradepulse.order_service.BaseEvent;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReservedEvent extends BaseEvent {

    private UUID reservationId;

}
