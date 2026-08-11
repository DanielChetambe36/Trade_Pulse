package org.tradepulse.payment_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.payment_service.Refund;
import org.tradepulse.payment_service.RefundStatus;

import java.util.List;
import java.util.UUID;

@Repository
public interface RefundRepository extends JpaRepository<Refund, UUID> {

    List<Refund> findByPaymentId(UUID paymentId);

    List<Refund> findByCustomerId(UUID customerId);

    List<Refund> findByStatus(RefundStatus status);
}
