package org.tradepulse.order_service;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShipmentItemResponse {

    private UUID orderItemId;

    private String productName;

    private Integer quantity;

}
