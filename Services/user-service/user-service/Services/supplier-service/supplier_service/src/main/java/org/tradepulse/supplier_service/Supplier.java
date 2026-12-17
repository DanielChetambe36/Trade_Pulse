package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "suppliers",
        indexes = {
                @Index(
                        name = "idx_supplier_business_name",
                        columnList = "business_name"
                ),
                @Index(
                        name = "idx_supplier_status",
                        columnList = "status"
                ),
                @Index(
                        name = "idx_supplier_verification_status",
                        columnList = "verification_status"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /*
     * ==========================================================
     * Identity
     * ==========================================================
     */

    @Column(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private UUID userId;


    /*
     * ==========================================================
     * Business Information
     * ==========================================================
     */

    @Column(
            name = "business_name",
            nullable = false,
            length = 150
    )
    private String businessName;

    @Column(
            name = "registration_number",
            length = 100
    )
    private String registrationNumber;

    @Column(
            name = "business_type",
            length = 50
    )
    private String businessType;

    @Column(
            name = "description",
            columnDefinition = "TEXT"
    )
    private String description;


    /*
     * ==========================================================
     * Contact Information
     * ==========================================================
     */

    @Column(
            name = "phone",
            length = 30
    )
    private String phone;

    @Column(
            name = "email",
            length = 150
    )
    private String email;

    @Column(
            name = "website",
            length = 255
    )
    private String website;

    @Column(
            name = "logo_url",
            length = 500
    )
    private String logoUrl;


    /*
     * ==========================================================
     * Status
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private SupplierStatus status =
            SupplierStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "verification_status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private SupplierVerificationStatus verificationStatus =
            SupplierVerificationStatus.UNVERIFIED;


    /*
     * ==========================================================
     * Metrics
     * ==========================================================
     */

    @Column(
            name = "rating"
    )
    @Builder.Default
    private Double rating = 0.0;

    @Column(
            name = "total_orders",
            nullable = false
    )
    @Builder.Default
    private Long totalOrders = 0L;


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


    /*
     * ==========================================================
     * Lifecycle
     * ==========================================================
     */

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


    /*
     * ==========================================================
     * Enums
     * ==========================================================
     */

    public enum SupplierStatus {
        PENDING,
        ACTIVE,
        SUSPENDED,
        BLOCKED,
        INACTIVE
    }

    public enum SupplierVerificationStatus {
        UNVERIFIED,
        PENDING,
        VERIFIED,
        REJECTED
    }
}