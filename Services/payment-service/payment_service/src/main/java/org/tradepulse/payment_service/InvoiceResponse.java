package org.tradepulse.payment_service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record InvoiceResponse(

        String invoiceNumber,

        String paymentReference,

        BigDecimal amount,

        String currency,

        LocalDateTime issuedAt
) {
}
