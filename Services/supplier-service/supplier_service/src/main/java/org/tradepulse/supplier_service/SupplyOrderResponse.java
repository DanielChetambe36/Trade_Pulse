package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplyOrder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOrderResponse {

    private UUID id;

    private String orderNumber;

    private UUID supplierId;

    private UUID shopId;

    private UUID supplyOfferId;

    private UUID productId;

    private Integer quantity;

    private Integer fulfilledQuantity;

    private BigDecimal unitPrice;

    private BigDecimal subtotal;

    private BigDecimal shippingCost;

    private BigDecimal totalAmount;

    private SupplyOrder.SupplyOrderStatus status;

    private Instant expectedDeliveryDate;

    private Instant shippedAt;

    private Instant deliveredAt;

    private Instant completedAt;

    private Instant cancelledAt;

    private Instant createdAt;

    private Instant updatedAt;
}
