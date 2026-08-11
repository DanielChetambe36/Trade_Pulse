package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "supplier_addresses",
        indexes = {
                @Index(
                        name = "idx_supplier_address_supplier_id",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_supplier_address_type",
                        columnList = "address_type"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /*
     * ==========================================================
     * Supplier
     * ==========================================================
     */

    @Column(
            name = "supplier_id",
            nullable = false
    )
    private UUID supplierId;


    /*
     * ==========================================================
     * Address Type
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "address_type",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private AddressType addressType =
            AddressType.WAREHOUSE;


    /*
     * ==========================================================
     * Address Information
     * ==========================================================
     */

    @Column(
            name = "address_line1",
            nullable = false,
            length = 255
    )
    private String addressLine1;

    @Column(
            name = "address_line2",
            length = 255
    )
    private String addressLine2;

    @Column(
            name = "city",
            nullable = false,
            length = 100
    )
    private String city;

    @Column(
            name = "county",
            length = 100
    )
    private String county;

    @Column(
            name = "country",
            nullable = false,
            length = 100
    )
    private String country;

    @Column(
            name = "postal_code",
            length = 30
    )
    private String postalCode;


    /*
     * ==========================================================
     * Geographical Coordinates
     *
     * Useful later for supplier -> shop fulfillment.
     * ==========================================================
     */

    @Column(
            name = "latitude"
    )
    private Double latitude;

    @Column(
            name = "longitude"
    )
    private Double longitude;


    /*
     * ==========================================================
     * Contact
     * ==========================================================
     */

    @Column(
            name = "contact_name",
            length = 150
    )
    private String contactName;

    @Column(
            name = "contact_phone",
            length = 30
    )
    private String contactPhone;


    /*
     * ==========================================================
     * Flags
     * ==========================================================
     */

    @Column(
            name = "is_primary",
            nullable = false
    )
    @Builder.Default
    private Boolean primary = false;

    @Column(
            name = "is_active",
            nullable = false
    )
    @Builder.Default
    private Boolean active = true;


    /*
     * ==========================================================
     * Audit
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


    public enum AddressType {

        HEADQUARTERS,

        WAREHOUSE,

        DISTRIBUTION_CENTER,

        BRANCH,

        OFFICE
    }
}
