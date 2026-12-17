package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.tradepulse.payment_service.CheckoutSummaryResponse;
import org.tradepulse.payment_service.InvalidPaymentException;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CheckoutClient {

    private final RestClient restClient;

    @Value("${services.checkout.url}")
    private String checkoutServiceUrl;

    public CheckoutSummaryResponse getCheckoutSession(
            UUID checkoutSessionId) {

        try {

            return restClient.get()
                    .uri(checkoutServiceUrl +
                                    "/checkout/session/{id}",
                            checkoutSessionId)
                    .retrieve()
                    .body(CheckoutSummaryResponse.class);

        } catch (RestClientException ex) {

            throw new InvalidPaymentException(
                    "Unable to retrieve checkout session.");
        }
    }
}
