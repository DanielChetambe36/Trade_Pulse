package org.tradepulse.order_service;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.OrderStatus;
import org.tradepulse.order_service.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class OrderSpecification {

    private OrderSpecification() {
    }

    public static Specification<Order> filter(
            UUID customerId,
            UUID shopId,
            OrderStatus orderStatus,
            PaymentStatus paymentStatus,
            LocalDateTime startDate,
            LocalDateTime endDate,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            String orderNumber
    ) {

        return (root, query, cb) -> {

            var predicates = new ArrayList<Predicate>();

            if (customerId != null) {
                predicates.add(
                        cb.equal(root.get("customerId"), customerId)
                );
            }

            if (shopId != null) {
                predicates.add(
                        cb.equal(root.get("shopId"), shopId)
                );
            }

            if (orderStatus != null) {
                predicates.add(
                        cb.equal(root.get("status"), orderStatus)
                );
            }

            if (paymentStatus != null) {
                predicates.add(
                        cb.equal(root.get("paymentStatus"), paymentStatus)
                );
            }

            if (startDate != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("orderedAt"),
                                startDate
                        )
                );
            }

            if (endDate != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("orderedAt"),
                                endDate
                        )
                );
            }

            if (minAmount != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("totalAmount"),
                                minAmount
                        )
                );
            }

            if (maxAmount != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("totalAmount"),
                                maxAmount
                        )
                );
            }

            if (orderNumber != null && !orderNumber.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("orderNumber")),
                                "%" + orderNumber.toLowerCase() + "%"
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

}