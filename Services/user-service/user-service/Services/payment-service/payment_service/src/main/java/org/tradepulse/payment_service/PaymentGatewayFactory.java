package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.tradepulse.payment_service.PaymentProvider;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PaymentGatewayFactory {

    private final List<PaymentGateway> gateways;

    public PaymentGateway getGateway(
            PaymentProvider provider) {

        return gateways.stream()
                .filter(gateway ->
                        gateway.supports(provider.name()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unsupported payment provider: " + provider));
    }
}
