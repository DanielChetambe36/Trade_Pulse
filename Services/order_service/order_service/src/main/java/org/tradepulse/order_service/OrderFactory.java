package org.tradepulse.order_service;

import org.tradepulse.order_service.ProductSnapshotDto;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.OrderEstimateResponse;
import org.tradepulse.order_service.Order;

import java.util.List;

public interface OrderFactory {

    Order create(
            CreateOrderRequest request,
            List<ProductSnapshotDto> products,
            OrderEstimateResponse estimate,
            String orderNumber
    );

}
