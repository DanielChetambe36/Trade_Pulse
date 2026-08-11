package org.tradepulse.order_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.order_service.CancelOrderRequest;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.EstimateOrderRequest;
import org.tradepulse.order_service.ReturnRequest;
import org.tradepulse.order_service.ValidateOrderRequest;
import org.tradepulse.order_service.OrderEstimateResponse;
import org.tradepulse.order_service.OrderResponse;
import org.tradepulse.order_service.ValidationResponse;

import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderEstimateResponse estimateOrder(
            EstimateOrderRequest request
    );

    ValidationResponse validateOrder(
            ValidateOrderRequest request
    );

    Page<OrderResponse> getOrders(
            Pageable pageable
    );

    OrderResponse getOrderById(
            UUID orderId
    );

    Page<OrderResponse> getOrderHistory(
            Pageable pageable
    );

    OrderResponse reorder(
            UUID orderId
    );

    void confirmDelivery(
            UUID orderId
    );

    void cancelOrder(
            UUID orderId,
            CancelOrderRequest request
    );

    void requestReturn(
            UUID orderId,
            ReturnRequest request
    );

}
