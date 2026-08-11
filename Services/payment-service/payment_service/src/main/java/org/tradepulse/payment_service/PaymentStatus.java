package org.tradepulse.payment_service;

public enum PaymentStatus {

    PENDING,

    PROCESSING,

    AUTHORIZED,

    PAID,

    FAILED,

    CANCELLED,

    REFUNDED,

    PARTIALLY_REFUNDED,

    EXPIRED
}
