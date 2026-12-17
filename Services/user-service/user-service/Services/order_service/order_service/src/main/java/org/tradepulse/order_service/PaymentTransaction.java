package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.PaymentProvider;
import org.tradepulse.order_service.PaymentTransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payment_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent order.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false
    )
    private Order order;

    /**
     * Payment Service reference.
     */
    @Column(nullable = false)
    private UUID paymentId;

    /**
     * External provider reference.
     */
    private String providerTransactionId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentProvider provider;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentTransactionStatus status;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    /**
     * Optional failure reason.
     */
    @Column(length = 500)
    private String failureReason;

    /**
     * Payment metadata (JSON).
     */
    @Lob
    private String metadata;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime completedAt;

    @PrePersist
    public void prePersist() {

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

        if (currency == null) {
            currency = "KES";
        }

        if (status == null) {
            status = PaymentTransactionStatus.PENDING;
        }

    }

}
