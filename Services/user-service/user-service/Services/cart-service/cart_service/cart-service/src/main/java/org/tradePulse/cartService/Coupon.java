package org.tradePulse.cartService;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "coupons")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Promotion Service reference.
     */
    @Column(name = "promotion_id")
    private UUID promotionId;

    /**
     * Coupon code entered by customer.
     */
    @Column(nullable = false, unique = true)
    private String code;

    /**
     * Promotion display name.
     */
    @Column(nullable = false)
    private String name;

    /**
     * FIXED
     * PERCENTAGE
     * FREE_SHIPPING
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiscountType discountType;

    /**
     * Example:
     *
     * 10
     * means
     * 10%
     *
     * OR
     *
     * KSh 500
     */
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal discountValue;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id")
    private Cart cart;

    /**
     * Actual amount deducted
     * from THIS cart.
     */
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal appliedDiscount;

    @Column(nullable = false)
    private Boolean valid;

    @Column(nullable = false)
    private LocalDateTime appliedAt;

    @PrePersist
    public void onCreate() {

        appliedAt = LocalDateTime.now();

        if (valid == null) {

            valid = true;

        }

    }

}
