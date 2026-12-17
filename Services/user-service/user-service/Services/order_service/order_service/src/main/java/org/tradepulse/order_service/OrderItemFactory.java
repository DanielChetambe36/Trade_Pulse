package org.tradepulse.order_service;

import org.tradepulse.order_service.ProductSnapshotDto;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.OrderItem;

import java.util.List;

public interface OrderItemFactory {

    List<OrderItem> createItems(
            Order order,
            CreateOrderRequest request,
            List<ProductSnapshotDto> products
    );

}
