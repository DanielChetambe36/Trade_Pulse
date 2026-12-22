package org.tradepulse.inventory_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "stock_reservations",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_stock_reservation_order_supplier_product",
                        columnNames = {
                                "order_id",
                                "supplier_id",
                                "product_id"
                        }
                )
        },
        indexes = {
                @Index(
                        name = "idx_stock_reservation_supplier",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_stock_reservation_product",
                        columnList = "product_id"
                ),
                @Index(
                        name = "idx_stock_reservation_order",
                        columnList = "order_id"
                ),
                @Index(
                        name = "idx_stock_reservation_status",
                        columnList = "status"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    /*
     * ==========================================================
     * SUPPLIER
     * ==========================================================
     */

    @Column(
            name = "supplier_id",
            nullable = false
    )
    private UUID supplierId;


    /*
     * ==========================================================
     * PRODUCT
     * ==========================================================
     */

    @Column(
            name = "product_id",
            nullable = false
    )
    private UUID productId;


    /*
     * ==========================================================
     * SUPPLY ORDER
     * ==========================================================
     */

    @Column(
            name = "order_id",
            nullable = false
    )
    private UUID orderId;


    @Column(
            name = "order_number",
            nullable = false,
            length = 100
    )
    private String orderNumber;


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
    private ReservationStatus status =
            ReservationStatus.RESERVED;


    /*
     * ==========================================================
     * TIMESTAMPS
     * ==========================================================
     */

    @Column(
            name = "reserved_at",
            nullable = false
    )
    @Builder.Default
    private Instant reservedAt =
            Instant.now();


    @Column(
            name = "confirmed_at"
    )
    private Instant confirmedAt;


    @Column(
            name = "released_at"
    )
    private Instant releasedAt;


    @Column(
            name = "consumed_at"
    )
    private Instant consumedAt;


    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    @Builder.Default
    private Instant createdAt =
            Instant.now();


    @Column(
            name = "updated_at",
            nullable = false
    )
    @Builder.Default
    private Instant updatedAt =
            Instant.now();


    @PreUpdate
    protected void onUpdate() {

        updatedAt = Instant.now();
    }


    public enum ReservationStatus {

        RESERVED,

        CONFIRMED,

        RELEASED,

        CONSUMED,

        FAILED
    }
}
