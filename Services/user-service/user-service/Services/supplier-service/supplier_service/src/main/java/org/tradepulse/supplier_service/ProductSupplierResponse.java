package org.tradepulse.supplier_service;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSupplierResponse {

    private UUID supplierId;

    private UUID productId;

    private String supplierName;

    private String supplierLogoUrl;

    private Boolean verified;

    private Boolean preferredSupplier;

    private BigDecimal wholesalePrice;

    private String currency;

    private Integer minimumOrderQuantity;

    private Integer availableQuantity;

    private Integer leadTimeDays;

    private Boolean availableForOrder;

    private String status;
}
