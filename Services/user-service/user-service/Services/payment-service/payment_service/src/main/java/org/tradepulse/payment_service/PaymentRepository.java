package org.tradepulse.payment_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.payment_service.Payment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    Optional<Payment> findByPaymentReference(String paymentReference);

    Optional<Payment> findByTransactionReference(String transactionReference);

    List<Payment> findByCustomerId(UUID customerId);

    List<Payment> findByOrderId(UUID orderId);

    List<Payment> findByCheckoutSessionId(UUID checkoutSessionId);

    boolean existsByPaymentReference(String paymentReference);

    boolean existsByTransactionReference(String transactionReference);
}
