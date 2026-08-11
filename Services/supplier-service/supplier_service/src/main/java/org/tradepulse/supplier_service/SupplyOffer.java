package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "supply_offers",
        indexes = {
                @Index(
                        name = "idx_supply_offer_supplier_id",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_supply_offer_product_id",
                        columnList = "product_id"
                ),
                @Index(
                        name = "idx_supply_offer_status",
                        columnList = "status"
                ),
                @Index(
                        name = "idx_supply_offer_supplier_product",
                        columnList = "supplier_id, product_id"
                )
        },
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_supply_offer_supplier_product",
                        columnNames = {
                                "supplier_id",
                                "product_id"
                        }
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOffer {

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
     *
     * Product belongs to Product Service.
     *
     * We store only the external product ID.
     * ==========================================================
     */

    @Column(
            name = "product_id",
            nullable = false
    )
    private UUID productId;


    /*
     * ==========================================================
     * SUPPLIER SKU
     * ==========================================================
     */

    @Column(
            name = "supplier_sku",
            length = 100
    )
    private String supplierSku;


    /*
     * ==========================================================
     * COMMERCIAL INFORMATION
     * ==========================================================
     */

    @Column(
            name = "wholesale_price",
            nullable = false,
            precision = 19,
            scale = 4
    )
    private BigDecimal wholesalePrice;


    @Column(
            name = "currency",
            nullable = false,
            length = 3
    )
    @Builder.Default
    private String currency = "KES";


    /*
     * ==========================================================
     * ORDER QUANTITY
     * ==========================================================
     */

    @Column(
            name = "minimum_order_quantity",
            nullable = false
    )
    @Builder.Default
    private Integer minimumOrderQuantity = 1;


    @Column(
            name = "maximum_order_quantity"
    )
    private Integer maximumOrderQuantity;


    /*
     * ==========================================================
     * SUPPLY AVAILABILITY
     *
     * This is supplier-side availability.
     *
     * It is NOT shop inventory.
     * ==========================================================
     */

    @Column(
            name = "available_quantity",
            nullable = false
    )
    @Builder.Default
    private Integer availableQuantity = 0;


    /*
     * ==========================================================
     * LEAD TIME
     * ==========================================================
     */

    @Column(
            name = "lead_time_days",
            nullable = false
    )
    @Builder.Default
    private Integer leadTimeDays = 1;


    /*
     * ==========================================================
     * AVAILABILITY
     * ==========================================================
     */

    @Column(
            name = "available_for_order",
            nullable = false
    )
    @Builder.Default
    private Boolean availableForOrder = true;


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
    private SupplyOfferStatus status =
            SupplyOfferStatus.DRAFT;


    /*
     * ==========================================================
     * DESCRIPTION / NOTES
     * ==========================================================
     */

    @Column(
            name = "supplier_notes",
            columnDefinition = "TEXT"
    )
    private String supplierNotes;


    /*
     * ==========================================================
     * VALIDITY
     * ==========================================================
     */

    @Column(
            name = "valid_from"
    )
    private Instant validFrom;

    @Column(
            name = "valid_until"
    )
    private Instant validUntil;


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
    }


    @PreUpdate
    protected void onUpdate() {

        updatedAt = Instant.now();
    }


    public enum SupplyOfferStatus {

        DRAFT,

        ACTIVE,

        PAUSED,

        OUT_OF_STOCK,

        EXPIRED,

        DISCONTINUED
    }
}
