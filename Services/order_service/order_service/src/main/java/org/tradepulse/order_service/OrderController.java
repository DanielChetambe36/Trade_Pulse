package org.tradepulse.order_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.order_service.EventResponse;
import org.tradepulse.order_service.OrderService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse createOrder(
            @Valid @RequestBody CreateOrderRequest request
    ) {
        return orderService.createOrder(request);
    }

    @PostMapping("/estimate")
    public OrderEstimateResponse estimate(
            @Valid @RequestBody EstimateOrderRequest request
    ) {
        return orderService.estimateOrder(request);
    }

    @PostMapping("/validate")
    public ValidationResponse validate(
            @Valid @RequestBody ValidateOrderRequest request
    ) {
        return orderService.validateOrder(request);
    }

    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.getOrders();
    }

    @GetMapping("/history")
    public List<OrderResponse> getOrderHistory() {
        return orderService.getOrderHistory();
    }

    @GetMapping("/{orderId}")
    public OrderResponse getOrder(
            @PathVariable UUID orderId
    ) {
        return orderService.getOrder(orderId);
    }

    @PostMapping("/{orderId}/cancel")
    public OrderResponse cancelOrder(
            @PathVariable UUID orderId,
            @RequestBody CancelOrderRequest request
    ) {
        return orderService.cancelOrder(orderId, request);
    }

    @PostMapping("/{orderId}/confirm")
    public OrderResponse confirmDelivery(
            @PathVariable UUID orderId
    ) {
        return orderService.confirmDelivery(orderId);
    }

    @PostMapping("/{orderId}/return")
    public OrderResponse requestReturn(
            @PathVariable UUID orderId,
            @RequestBody ReturnRequest request
    ) {
        return orderService.requestReturn(orderId, request);
    }

    @PostMapping("/{orderId}/reorder")
    public OrderResponse reorder(
            @PathVariable UUID orderId
    ) {
        return orderService.reorder(orderId);
    }

    @GetMapping("/{orderId}/events")
    public List<EventResponse> getEvents(
            @PathVariable UUID orderId
    ) {
        return orderService.getOrderEvents(orderId);
    }

}
