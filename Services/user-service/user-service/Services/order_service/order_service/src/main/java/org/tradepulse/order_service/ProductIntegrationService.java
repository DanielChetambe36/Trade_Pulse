package org.tradepulse.order_service;

import org.tradepulse.order_service.ProductSnapshotDto;

import java.util.List;
import java.util.UUID;

public interface ProductIntegrationService {

    List<ProductSnapshotDto> loadProductSnapshots(
            List<UUID> productIds
    );

    void validateProducts(
            List<ProductSnapshotDto> products
    );

}