package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.tradepulse.order_service.ProductSnapshotDto;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.OrderEstimateResponse;
import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.OrderFactory;
import org.tradepulse.order_service.OrderItemFactory;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderFactoryImpl
        implements OrderFactory {

    private final OrderItemFactory orderItemFactory;

    @Override
    public Order create(
            CreateOrderRequest request,
            List<ProductSnapshotDto> products,
            OrderEstimateResponse estimate,
            String orderNumber
    ) {

        Order order = Order.builder()
                .orderNumber(orderNumber)
                .customerId(request.getCustomerId())
                .subtotal(estimate.getSubtotal())
                .discount(estimate.getDiscount())
                .tax(estimate.getTax())
                .shippingFee(estimate.getShippingFee())
                .totalAmount(estimate.getTotalAmount())
                .createdAt(LocalDateTime.now())
                .build();

        order.setItems(
                orderItemFactory.createItems(
                        order,
                        request,
                        products
                )
        );

        return order;

    }

}
