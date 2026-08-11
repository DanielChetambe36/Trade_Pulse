package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "supply_orders",
        indexes = {
                @Index(
                        name = "idx_supply_orders_supplier",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_supply_orders_shop",
                        columnList = "shop_id"
                ),
                @Index(
                        name = "idx_supply_orders_offer",
                        columnList = "supply_offer_id"
                ),
                @Index(
                        name = "idx_supply_orders_status",
                        columnList = "status"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    /*
     * ==========================================================
     * IDENTIFIERS
     * ==========================================================
     */

    @Column(
            name = "order_number",
            nullable = false,
            unique = true,
            length = 50
    )
    private String orderNumber;


    @Column(
            name = "supplier_id",
            nullable = false
    )
    private UUID supplierId;


    @Column(
            name = "shop_id",
            nullable = false
    )
    private UUID shopId;


    @Column(
            name = "supply_offer_id",
            nullable = false
    )
    private UUID supplyOfferId;


    @Column(
            name = "product_id",
            nullable = false
    )
    private UUID productId;


    /*
     * ==========================================================
     * QUANTITY
     * ==========================================================
     */

    @Column(
            name = "quantity",
            nullable = false
    )
    private Integer quantity;


    @Column(
            name = "fulfilled_quantity",
            nullable = false
    )
    @Builder.Default
    private Integer fulfilledQuantity = 0;


    /*
     * ==========================================================
     * PRICING
     * ==========================================================
     */

    @Column(
            name = "unit_price",
            nullable = false,
            precision = 19,
            scale = 4
    )
    private BigDecimal unitPrice;


    @Column(
            name = "subtotal",
            nullable = false,
            precision = 19,
            scale = 4
    )
    private BigDecimal subtotal;


    @Column(
            name = "shipping_cost",
            precision = 19,
            scale = 4
    )
    @Builder.Default
    private BigDecimal shippingCost =
            BigDecimal.ZERO;


    @Column(
            name = "total_amount",
            nullable = false,
            precision = 19,
            scale = 4
    )
    private BigDecimal totalAmount;

    @Column(
            name = "inventory_reservation_id"
    )
    private UUID inventoryReservationId;


    @Column(
            name = "stock_reserved_at"
    )
    private Instant stockReservedAt;


    @Column(
            name = "stock_confirmed_at"
    )
    private Instant stockConfirmedAt;


    /*
     * ==========================================================
     * STATUS
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private SupplyOrderStatus status =
            SupplyOrderStatus.PENDING;


    /*
     * ==========================================================
     * DELIVERY
     * ==========================================================
     */

    @Column(
            name = "expected_delivery_date"
    )
    private Instant expectedDeliveryDate;


    @Column(
            name = "shipped_at"
    )
    private Instant shippedAt;


    @Column(
            name = "delivered_at"
    )
    private Instant deliveredAt;


    @Column(
            name = "completed_at"
    )
    private Instant completedAt;


    @Column(
            name = "cancelled_at"
    )
    private Instant cancelledAt;


    /*
     * ==========================================================
     * AUDIT
     * ==========================================================
     */

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    @Builder.Default
    private Instant createdAt = Instant.now();


    @Column(
            name = "updated_at",
            nullable = false
    )
    @Builder.Default
    private Instant updatedAt = Instant.now();


    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }


    public enum SupplyOrderStatus {

        DRAFT,

        PENDING,

        CONFIRMED,

        REJECTED,

        PROCESSING,

        SHIPPED,

        DELIVERED,

        COMPLETED,

        CANCELLED
    }
}
