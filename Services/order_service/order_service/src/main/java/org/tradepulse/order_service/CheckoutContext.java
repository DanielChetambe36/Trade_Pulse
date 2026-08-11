package org.tradepulse.order_service;

import lombok.Builder;
import lombok.Data;
import org.tradepulse.order_service.InventoryReservationResponse;
import org.tradepulse.order_service.ProductSnapshotDto;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.Order;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class CheckoutContext {

    private CreateOrderRequest request;

    private List<ProductSnapshotDto> productSnapshots;

    private InventoryReservationResponse reservation;

    private Order order;

    private UUID paymentId;

}
