package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.OrderReview;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewRepository
        extends JpaRepository<OrderReview, UUID> {

    Optional<OrderReview> findByOrderId(UUID orderId);

    List<OrderReview> findByShopId(UUID shopId);

    List<OrderReview> findByCustomerId(UUID customerId);

}
