package org.tradepulse.order_service;

import org.tradepulse.order_service.Invoice;
import org.tradepulse.order_service.Order;

import java.util.UUID;

public interface InvoiceFactory {

    Invoice create(
            Order order,
            UUID paymentId
    );

}
