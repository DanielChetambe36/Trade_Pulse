package org.tradepulse.order_service;

import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.ValidateOrderRequest;
import org.tradepulse.order_service.ValidationResponse;

public interface ValidationService {

    void validate(CreateOrderRequest request);

    ValidationResponse validateCheckout(
            ValidateOrderRequest request
    );

}
