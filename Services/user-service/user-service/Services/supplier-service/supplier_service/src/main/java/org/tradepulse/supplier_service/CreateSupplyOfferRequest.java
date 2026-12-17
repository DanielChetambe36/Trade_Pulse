package org.tradepulse.supplier_service;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSupplyOfferRequest {

    @NotNull(message = "Product ID is required")
    private UUID productId;


    @Size(max = 100)
    private String supplierSku;


    @NotNull(message = "Wholesale price is required")
    @DecimalMin(
            value = "0.01",
            message = "Wholesale price must be greater than zero"
    )
    private BigDecimal wholesalePrice;


    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 3)
    private String currency;


    @NotNull(message = "Minimum order quantity is required")
    @Min(
            value = 1,
            message = "Minimum order quantity must be at least 1"
    )
    private Integer minimumOrderQuantity;


    @Min(
            value = 1,
            message = "Maximum order quantity must be at least 1"
    )
    private Integer maximumOrderQuantity;


    @NotNull(message = "Available quantity is required")
    @Min(
            value = 0,
            message = "Available quantity cannot be negative"
    )
    private Integer availableQuantity;


    @NotNull(message = "Lead time is required")
    @Min(
            value = 0,
            message = "Lead time cannot be negative"
    )
    private Integer leadTimeDays;


    private Boolean availableForOrder;


    @Size(max = 5000)
    private String supplierNotes;


    private Instant validFrom;

    private Instant validUntil;
}
