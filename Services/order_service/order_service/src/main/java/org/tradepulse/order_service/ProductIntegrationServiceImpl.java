package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradepulse.order_service.ProductClient;
import org.tradepulse.order_service.ProductSnapshotDto;
import org.tradepulse.order_service.InvalidOrderException;
import org.tradepulse.order_service.ProductIntegrationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductIntegrationServiceImpl
        implements ProductIntegrationService {

    private final ProductClient productClient;

    @Override
    public List<ProductSnapshotDto> loadProductSnapshots(
            List<java.util.UUID> productIds
    ) {

        return productClient.getProductSnapshots(productIds);

    }

    @Override
    public void validateProducts(
            List<ProductSnapshotDto> products
    ) {

        if (products.isEmpty()) {
            throw new InvalidOrderException(
                    "No products found."
            );
        }

        boolean inactive = products.stream()
                .anyMatch(p -> Boolean.FALSE.equals(p.getActive()));

        if (inactive) {
            throw new InvalidOrderException(
                    "One or more products are inactive."
            );
        }

    }

}