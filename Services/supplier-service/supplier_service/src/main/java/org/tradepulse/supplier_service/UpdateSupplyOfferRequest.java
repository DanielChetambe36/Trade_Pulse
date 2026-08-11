package org.tradepulse.supplier_service;

import jakarta.validation.constraints.*;
import lombok.*;
import org.tradepulse.supplier_service.SupplyOffer;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplyOfferRequest {

    @Size(max = 100)
    private String supplierSku;


    @DecimalMin("0.01")
    private BigDecimal wholesalePrice;


    @Size(min = 3, max = 3)
    private String currency;


    @Min(1)
    private Integer minimumOrderQuantity;


    @Min(1)
    private Integer maximumOrderQuantity;


    @Min(0)
    private Integer availableQuantity;


    @Min(0)
    private Integer leadTimeDays;


    private Boolean availableForOrder;


    @Size(max = 5000)
    private String supplierNotes;


    private Instant validFrom;

    private Instant validUntil;


    private SupplyOffer.SupplyOfferStatus status;
}
