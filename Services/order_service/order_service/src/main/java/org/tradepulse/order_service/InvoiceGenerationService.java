package org.tradepulse.order_service;

import org.tradepulse.order_service.Invoice;
import org.tradepulse.order_service.Order;

import java.util.UUID;

public interface InvoiceGenerationService {

    @Override
    public Invoice generate(
            Order order,
            UUID paymentId
    ) {
        return invoiceFactory.create(order, paymentId);
    }

}
