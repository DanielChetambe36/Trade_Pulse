package org.tradePulse.cartService;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent Cart
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    /**
     * Product Service reference
     */
    @Column(name = "product_id", nullable = false)
    private UUID productId;

    /**
     * Shop that owns this inventory
     */
    @Column(name = "shop_id", nullable = false)
    private UUID shopId;

    /**
     * Seller or merchant
     */
    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    /**
     * Snapshot fields
     * Stored for faster cart loading.
     */
    @Column(nullable = false)
    private String productName;

    private String sku;

    private String imageUrl;

    /**
     * Price when added to cart.
     */
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable =false, precision = 19, scale = 2)
    private BigDecimal subtotal;

    /**
     * Updated after inventory validation.
     */
    @Builder.Default
    @Column(nullable = false)
    private Boolean available = true;

    /**
     * Optional product variant.
     * Example:
     * XL
     * Red
     * 5kg
     */
    private String variant;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

        updatedAt = LocalDateTime.now();

        calculateSubtotal();

    }

    @PreUpdate
    public void onUpdate() {

        updatedAt = LocalDateTime.now();

        calculateSubtotal();

    }

    public void calculateSubtotal() {

        if (unitPrice != null && quantity != null) {

            subtotal = unitPrice.multiply(
                    BigDecimal.valueOf(quantity)
            );

        }

    }

}
