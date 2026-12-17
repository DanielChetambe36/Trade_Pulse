package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.OrderEvent;

import java.util.List;
import java.util.UUID;

public interface EventRepository
        extends JpaRepository<OrderEvent, UUID> {

    List<OrderEvent> findByOrderIdOrderByOccurredAtAsc(UUID orderId);

}
