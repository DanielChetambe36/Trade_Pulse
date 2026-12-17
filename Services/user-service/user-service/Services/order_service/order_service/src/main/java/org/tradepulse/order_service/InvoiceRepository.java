package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.Invoice;

import java.util.Optional;
import java.util.UUID;

public interface InvoiceRepository
        extends JpaRepository<Invoice, UUID> {

    Optional<Invoice> findByOrderId(UUID orderId);

    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

}
