package org.tradepulse.order_service;

public enum ShipmentStatus {

    CREATED,

    PENDING_PICKUP,

    PICKED_UP,

    IN_TRANSIT,

    ARRIVED_AT_HUB,

    OUT_FOR_DELIVERY,

    DELIVERED,

    FAILED_DELIVERY,

    RETURN_TO_SENDER,

    RETURNED,

    CANCELLED

}
