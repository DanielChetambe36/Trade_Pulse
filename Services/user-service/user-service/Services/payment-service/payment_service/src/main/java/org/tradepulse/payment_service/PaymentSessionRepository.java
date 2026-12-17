package org.tradepulse.payment_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.payment_service.PaymentSession;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentSessionRepository extends JpaRepository<PaymentSession, UUID> {

    Optional<PaymentSession> findByCheckoutSessionId(UUID checkoutSessionId);

    List<PaymentSession> findByCustomerId(UUID customerId);

    List<PaymentSession> findByOrderId(UUID orderId);

    boolean existsByCheckoutSessionId(UUID checkoutSessionId);
}
