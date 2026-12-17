package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplyOffer;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOfferResponse {

    private UUID id;

    private UUID supplierId;

    private UUID productId;

    private String supplierSku;

    private BigDecimal wholesalePrice;

    private String currency;

    private Integer minimumOrderQuantity;

    private Integer maximumOrderQuantity;

    private Integer availableQuantity;

    private Integer leadTimeDays;

    private Boolean availableForOrder;

    private SupplyOffer.SupplyOfferStatus status;

    private String supplierNotes;

    private Instant validFrom;

    private Instant validUntil;

    private Instant createdAt;

    private Instant updatedAt;
}
