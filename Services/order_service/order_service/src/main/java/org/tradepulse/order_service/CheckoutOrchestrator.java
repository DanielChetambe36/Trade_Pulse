package org.tradepulse.order_service;

import org.tradepulse.order_service.OrderResponse;

public interface CheckoutOrchestrator {

    OrderResponse checkout(
            CheckoutContext context
    );

}
