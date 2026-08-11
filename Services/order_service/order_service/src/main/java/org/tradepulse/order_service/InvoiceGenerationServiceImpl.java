package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradepulse.order_service.Invoice;
import org.tradepulse.order_service.Order;
import org.tradepulse.order_service.InvoiceStatus;
import org.tradepulse.order_service.InvoiceGenerationService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceGenerationServiceImpl
        implements InvoiceGenerationService {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd");

    @Override
    public Invoice generate(
            Order order,
            UUID paymentId
    ) {

        return Invoice.builder()
                .order(order)
                .invoiceNumber(generateInvoiceNumber())
                .customerId(order.getCustomerId())
                .shopId(order.getShopId())
                .subtotal(order.getSubtotal())
                .discount(order.getDiscount())
                .tax(order.getTax())
                .shippingFee(order.getShippingFee())
                .totalAmount(order.getTotalAmount())
                .currency(order.getCurrency())
                .paymentId(paymentId)
                .status(InvoiceStatus.ISSUED)
                .issuedAt(LocalDateTime.now())
                .build();

    }

    private String generateInvoiceNumber() {

        String date = LocalDateTime.now()
                .format(FORMATTER);

        String random = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();

        return "INV-" + date + "-" + random;

    }

}