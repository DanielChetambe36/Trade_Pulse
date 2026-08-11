package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplierDocument;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDocumentResponse {

    private UUID id;

    private UUID supplierId;

    private SupplierDocument.DocumentType documentType;

    private String documentName;

    private String documentUrl;

    private String documentNumber;

    private SupplierDocument.VerificationStatus verificationStatus;

    private String rejectionReason;

    private UUID verifiedBy;

    private Instant verifiedAt;

    private Instant issuedAt;

    private Instant expiresAt;

    private Instant createdAt;

    private Instant updatedAt;
}
