package org.tradepulse.order_service;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.tradepulse.order_service.ProductSnapshotDto;

import java.util.List;
import java.util.UUID;

@HttpExchange("/internal/products")
public interface ProductClient {

    @PostExchange("/snapshots")
    List<ProductSnapshotDto> getProductSnapshots(
            @RequestBody List<UUID> productIds
    );

}