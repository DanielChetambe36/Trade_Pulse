package org.tradepulse.order_service;

import org.springframework.stereotype.Service;
import org.tradepulse.order_service.EstimateOrderRequest;
import org.tradepulse.order_service.OrderEstimateResponse;
import org.tradepulse.order_service.PricingService;

import java.math.BigDecimal;

@Service
public class PricingServiceImpl
        implements PricingService {

    @Override
    public OrderEstimateResponse estimate(
            EstimateOrderRequest request
    ) {

        BigDecimal subtotal = BigDecimal.ZERO;

        /*
         * Product prices will eventually come
         * from Product Service.
         */

        BigDecimal discount = BigDecimal.ZERO;

        BigDecimal tax = BigDecimal.ZERO;

        BigDecimal shipping = BigDecimal.ZERO;

        BigDecimal total = subtotal
                .subtract(discount)
                .add(tax)
                .add(shipping);

        return OrderEstimateResponse.builder()
                .subtotal(subtotal)
                .discount(discount)
                .tax(tax)
                .shippingFee(shipping)
                .totalAmount(total)
                .build();

    }

}
