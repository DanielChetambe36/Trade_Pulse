package org.tradePulse.cartService;

import java.util.UUID;

public interface ShippingIntegrationService {

    ShippingEstimateDTO estimateShipping(
            Cart cart,
            UUID addressId
    );

}
