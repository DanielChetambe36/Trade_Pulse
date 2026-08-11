package org.tradepulse.supplier_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierSearchRequest {

    private String query;

    private String city;

    private String country;

    private Boolean verified;

    private Boolean active;
}
