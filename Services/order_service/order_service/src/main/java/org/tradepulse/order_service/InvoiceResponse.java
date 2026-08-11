package org.tradepulse.order_service;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceResponse {

    private String invoiceNumber;

    private BigDecimal subtotal;

    private BigDecimal discount;

    private BigDecimal tax;

    private BigDecimal shippingFee;

    private BigDecimal totalAmount;

    private String currency;

    private String pdfUrl;

    private LocalDateTime issuedAt;

}
