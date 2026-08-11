package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Related order.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false,
            unique = true
    )
    private Order order;

    /**
     * Invoice number.
     */
    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    /**
     * Customer reference.
     */
    @Column(nullable = false)
    private UUID customerId;

    /**
     * Shop reference.
     */
    @Column(nullable = false)
    private UUID shopId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceStatus status;

    /**
     * Financial snapshot.
     */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal discount;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal tax;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal shippingFee;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    /**
     * Currency.
     */
    @Column(nullable = false, length = 3)
    private String currency;

    /**
     * Payment reference.
     */
    private UUID paymentId;

    /**
     * Generated PDF location.
     */
    private String pdfUrl;

    /**
     * Issue and due dates.
     */
    @Column(nullable = false)
    private LocalDateTime issuedAt;

    private LocalDateTime dueAt;

    private LocalDateTime paidAt;

    @PrePersist
    public void prePersist() {

        if (issuedAt == null) {
            issuedAt = LocalDateTime.now();
        }

        if (status == null) {
            status = InvoiceStatus.DRAFT;
        }

        if (currency == null) {
            currency = "KES";
        }

    }

}
