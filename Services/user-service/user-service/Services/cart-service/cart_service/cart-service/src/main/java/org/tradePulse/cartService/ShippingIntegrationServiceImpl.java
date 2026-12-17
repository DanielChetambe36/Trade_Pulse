package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShippingIntegrationServiceImpl
        implements ShippingIntegrationService {

    private final ShippingClient shippingClient;

    @Override
    public ShippingEstimateDTO estimateShipping(
            Cart cart,
            UUID addressId
    ) {

        ShippingEstimateRequest request =
                ShippingEstimateRequest.builder()
                        .addressId(addressId)
                        .cartTotal(cart.getSubtotal())
                        .build();

        ShippingEstimateResponse response =
                shippingClient.estimate(request);

        return ShippingEstimateDTO.builder()
                .shippingCost(response.getShippingCost())
                .estimatedDays(response.getEstimatedDays())
                .courierName(response.getCourierName())
                .serviceType(response.getServiceType())
                .build();

    }

}
