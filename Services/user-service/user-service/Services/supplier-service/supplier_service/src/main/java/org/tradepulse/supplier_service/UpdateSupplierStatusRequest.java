package org.tradepulse.supplier_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.tradepulse.supplier_service.Supplier;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplierStatusRequest {

    @NotNull(message = "Supplier status is required")
    private Supplier.SupplierStatus status;
}
