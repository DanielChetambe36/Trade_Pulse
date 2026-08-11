package org.tradepulse.order_service;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String ORDER_CREATED =
            "order.created";

    public static final String ORDER_CANCELLED =
            "order.cancelled";

    public static final String ORDER_CONFIRMED =
            "order.confirmed";

    public static final String PAYMENT_COMPLETED =
            "payment.completed";

    public static final String PAYMENT_FAILED =
            "payment.failed";

    public static final String INVENTORY_RESERVED =
            "inventory.reserved";

    public static final String INVENTORY_RELEASED =
            "inventory.released";

    public static final String COURIER_ASSIGNED =
            "courier.assigned";

}