package org.tradepulse.payment_service;

public record PaymentGatewayResult(

        boolean success,

        String transactionReference,

        String providerReference,

        String authorizationCode,

        String failureReason

) {
}
