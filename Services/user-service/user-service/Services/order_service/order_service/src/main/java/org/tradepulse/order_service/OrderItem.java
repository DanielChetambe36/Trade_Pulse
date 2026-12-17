package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent Order
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false
    )
    private Order order;

    /**
     * Product Service reference
     */
    @Column(nullable = false)
    private UUID productId;

    /**
     * Shop Service reference
     */
    @Column(nullable = false)
    private UUID shopId;

    /**
     * Product snapshot
     */
    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String sku;

    @Column(length = 1000)
    private String imageUrl;

    /**
     * Quantity ordered
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * Price at purchase
     */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal unitPrice;

    /**
     * Discount applied to one unit
     */
    @Column(nullable = false, precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal discount = BigDecimal.ZERO;

    /**
     * Tax applied to one unit
     */
    @Column(nullable = false, precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal tax = BigDecimal.ZERO;

    /**
     * Total price for this line
     */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @PrePersist
    @PreUpdate
    public void calculateTotal() {

        BigDecimal subtotal =
                unitPrice.multiply(BigDecimal.valueOf(quantity));

        BigDecimal totalDiscount =
                discount.multiply(BigDecimal.valueOf(quantity));

        BigDecimal totalTax =
                tax.multiply(BigDecimal.valueOf(quantity));

        totalPrice = subtotal
                .subtract(totalDiscount)
                .add(totalTax);
    }

}