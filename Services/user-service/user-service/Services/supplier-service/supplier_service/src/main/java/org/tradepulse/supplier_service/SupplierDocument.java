package org.tradepulse.supplier_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "supplier_documents",
        indexes = {
                @Index(
                        name = "idx_supplier_document_supplier_id",
                        columnList = "supplier_id"
                ),
                @Index(
                        name = "idx_supplier_document_status",
                        columnList = "verification_status"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDocument {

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
     * Document
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "document_type",
            nullable = false,
            length = 50
    )
    private DocumentType documentType;

    @Column(
            name = "document_name",
            nullable = false,
            length = 255
    )
    private String documentName;

    @Column(
            name = "document_url",
            nullable = false,
            length = 1000
    )
    private String documentUrl;

    @Column(
            name = "document_number",
            length = 150
    )
    private String documentNumber;


    /*
     * ==========================================================
     * Verification
     * ==========================================================
     */

    @Enumerated(EnumType.STRING)
    @Column(
            name = "verification_status",
            nullable = false,
            length = 30
    )
    @Builder.Default
    private VerificationStatus verificationStatus =
            VerificationStatus.PENDING;

    @Column(
            name = "rejection_reason",
            columnDefinition = "TEXT"
    )
    private String rejectionReason;

    @Column(
            name = "verified_by"
    )
    private UUID verifiedBy;

    @Column(
            name = "verified_at"
    )
    private Instant verifiedAt;


    /*
     * ==========================================================
     * Expiry
     * ==========================================================
     */

    @Column(
            name = "issued_at"
    )
    private Instant issuedAt;

    @Column(
            name = "expires_at"
    )
    private Instant expiresAt;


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


    public enum DocumentType {

        BUSINESS_REGISTRATION,

        TAX_CERTIFICATE,

        TRADING_LICENSE,

        WHOLESALE_LICENSE,

        IMPORT_EXPORT_LICENSE,

        OTHER
    }


    public enum VerificationStatus {

        PENDING,

        VERIFIED,

        REJECTED,

        EXPIRED
    }
}
