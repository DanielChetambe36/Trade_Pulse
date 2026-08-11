package org.tradepulse.order_service;

import org.tradepulse.order_service.InvoiceResponse;

import java.util.UUID;

public interface InvoiceService {

    InvoiceResponse getInvoice(
            UUID orderId
    );

}
