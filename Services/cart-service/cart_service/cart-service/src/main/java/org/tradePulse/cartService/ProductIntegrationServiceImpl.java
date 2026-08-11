package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradePulse.cartService.ProductClient;
import org.tradePulse.cartService.ProductResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductIntegrationServiceImpl
        implements ProductIntegrationService {

    private final ProductClient productClient;

    @Override
    public ProductResponse getProduct(UUID productId) {

        return productClient.getProduct(productId);

    }

}
