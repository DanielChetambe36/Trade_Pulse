package org.tradepulse.payment_service;

public final class EventTopics {

    private EventTopics() {
    }

    public static final String PAYMENT_COMPLETED =
            "payment.completed";

    public static final String PAYMENT_FAILED =
            "payment.failed";

    public static final String REFUND_PROCESSED =
            "refund.processed";

}
