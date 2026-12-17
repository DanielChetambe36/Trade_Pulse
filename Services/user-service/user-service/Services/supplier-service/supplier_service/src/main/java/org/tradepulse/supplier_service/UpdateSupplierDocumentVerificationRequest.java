package org.tradepulse.supplier_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.tradepulse.supplier_service.SupplierDocument;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplierDocumentVerificationRequest {

    @NotNull(message = "Verification status is required")
    private SupplierDocument.VerificationStatus verificationStatus;

    private String rejectionReason;
}
