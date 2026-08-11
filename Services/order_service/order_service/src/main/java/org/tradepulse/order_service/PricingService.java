package org.tradepulse.order_service;

import org.tradepulse.order_service.EstimateOrderRequest;
import org.tradepulse.order_service.OrderEstimateResponse;

public interface PricingService {

    OrderEstimateResponse estimate(
            EstimateOrderRequest request
    );

}
