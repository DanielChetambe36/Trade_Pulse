package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplierShop;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierShopResponse {

    private UUID id;

    private UUID supplierId;

    private UUID shopId;

    private SupplierShop.SupplierShopStatus status;

    private Boolean preferredSupplier;

    private String paymentTerms;

    private String deliveryTerms;

    private String notes;

    private Instant requestedAt;

    private Instant approvedAt;

    private Instant rejectedAt;

    private Instant createdAt;

    private Instant updatedAt;
}
