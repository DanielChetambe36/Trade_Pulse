package org.tradepulse.order_service;

import lombok.*;
import org.tradepulse.order_service.OrderStatus;
import org.tradepulse.order_service.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private UUID id;

    private String orderNumber;

    private UUID customerId;

    private OrderStatus status;

    private PaymentStatus paymentStatus;

    private BigDecimal subtotal;

    private BigDecimal discount;

    private BigDecimal tax;

    private BigDecimal shippingFee;

    private BigDecimal totalAmount;

    private LocalDateTime orderedAt;

    private List<OrderItemResponse> items;

}
