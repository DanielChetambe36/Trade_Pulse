package org.tradePulse.cartService;

import org.tradePulse.cartService.ProductResponse;

import java.util.UUID;

public interface ProductIntegrationService {

    ProductResponse getProduct(UUID productId);

}
