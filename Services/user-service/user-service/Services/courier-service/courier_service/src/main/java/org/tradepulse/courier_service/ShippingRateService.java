package org.tradepulse.courier_service;

import org.tradepulse.courier_service.dto.rate.*;

import java.util.List;
import java.util.UUID;

public interface ShippingRateService {

    ShippingRateResponse createRate(ShippingRateRequest request);

    ShippingRateResponse updateRate(UUID id, ShippingRateRequest request);

    ShippingRateResponse getRate(UUID id);

    List<ShippingRateResponse> getRates();

    void deleteRate(UUID id);

}
