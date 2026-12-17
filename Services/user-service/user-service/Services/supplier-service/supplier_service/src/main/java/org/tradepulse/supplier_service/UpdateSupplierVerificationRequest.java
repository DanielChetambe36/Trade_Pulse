package org.tradepulse.supplier_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.tradepulse.supplier_service.Supplier;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplierVerificationRequest {

    @NotNull(message = "Verification status is required")
    private Supplier.SupplierVerificationStatus verificationStatus;
}
