package org.tradepulse.order_service;

public enum OrderStatus {

    PENDING,

    VALIDATED,

    PAYMENT_PENDING,

    PAID,

    PROCESSING,

    FULFILLING,

    SHIPPED,

    OUT_FOR_DELIVERY,

    DELIVERED,

    CANCELLED,

    RETURN_REQUESTED,

    RETURNED,

    REFUNDED

}
