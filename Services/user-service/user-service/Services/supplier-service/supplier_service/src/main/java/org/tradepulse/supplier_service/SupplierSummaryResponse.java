package org.tradepulse.supplier_service.dto.supplier;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierSummaryResponse {

    private UUID id;

    private String businessName;

    private String displayName;

    private String logoUrl;

    private String city;

    private String country;

    private Boolean verified;

    private Boolean active;

    private Double rating;

    private Integer totalProducts;

    private Integer totalShops;
}