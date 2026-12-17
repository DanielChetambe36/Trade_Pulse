package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "supplier_shops",
        indexes = {
                @Index(
                        name = "idx_supplier_shop_supplier_id",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_supplier_shop_shop_id",
                        columnList = "shop_id"
                ),
                @Index(
                        name = "idx_supplier_shop_status",
                        columnList = "status"
                )
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_supplier_shop",
                        columnNames = {
                                "supplier_id",
                                "shop_id"
                        }
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierShop {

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
     * SHOP
     *
     * Shop belongs to Shop Service.
     * We therefore store only shopId.
     * ==========================================================
     */

    @Column(
            name = "shop_id",
            nullable = false
    )
    private UUID shopId;


    /*
     * ==========================================================
     * RELATIONSHIP
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private SupplierShopStatus status =
            SupplierShopStatus.PENDING;


    /*
     * ==========================================================
     * COMMERCIAL SETTINGS
     * ==========================================================
     */

    @Column(
            name = "preferred_supplier",
            nullable = false
    )
    @Builder.Default
    private Boolean preferredSupplier = false;


    @Column(
            name = "payment_terms",
            length = 100
    )
    private String paymentTerms;


    @Column(
            name = "delivery_terms",
            length = 255
    )
    private String deliveryTerms;


    @Column(
            name = "notes",
            columnDefinition = "TEXT"
    )
    private String notes;


    /*
     * ==========================================================
     * APPROVAL
     * ==========================================================
     */

    @Column(
            name = "requested_at",
            nullable = false
    )
    private Instant requestedAt;


    @Column(
            name = "approved_at"
    )
    private Instant approvedAt;


    @Column(
            name = "rejected_at"
    )
    private Instant rejectedAt;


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
    private Instant createdAt;


    @Column(
            name = "updated_at",
            nullable = false
    )
    private Instant updatedAt;


    @PrePersist
    protected void onCreate() {

        Instant now = Instant.now();

        createdAt = now;
        updatedAt = now;

        if (requestedAt == null) {
            requestedAt = now;
        }
    }


    @PreUpdate
    protected void onUpdate() {

        updatedAt = Instant.now();
    }


    public enum SupplierShopStatus {

        PENDING,

        ACTIVE,

        SUSPENDED,

        REJECTED,

        TERMINATED
    }
}
