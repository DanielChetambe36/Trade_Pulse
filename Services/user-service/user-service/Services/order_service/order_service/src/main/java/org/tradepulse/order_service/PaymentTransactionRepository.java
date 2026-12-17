package org.tradepulse.order_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.order_service.PaymentTransaction;

import java.util.List;
import java.util.UUID;

public interface PaymentTransactionRepository
        extends JpaRepository<PaymentTransaction, UUID> {

    List<PaymentTransaction> findByOrderId(UUID orderId);

    List<PaymentTransaction> findByPaymentId(UUID paymentId);

}
