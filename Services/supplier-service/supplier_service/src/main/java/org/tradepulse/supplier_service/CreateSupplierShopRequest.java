package org.tradepulse.supplier_service;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSupplierShopRequest {

    @NotNull(message = "Shop ID is required")
    private UUID shopId;


    @Size(max = 100)
    private String paymentTerms;


    @Size(max = 255)
    private String deliveryTerms;


    @Size(max = 5000)
    private String notes;
}
