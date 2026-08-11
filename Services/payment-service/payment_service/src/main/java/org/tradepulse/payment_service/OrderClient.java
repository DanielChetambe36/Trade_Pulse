package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderClient {

    private final RestClient restClient;

    @Value("${services.order.url}")
    private String orderServiceUrl;

    public void markOrderAsPaid(UUID orderId) {

        restClient.put()
                .uri(orderServiceUrl +
                                "/orders/{id}/paid",
                        orderId)
                .retrieve()
                .toBodilessEntity();
    }
}
