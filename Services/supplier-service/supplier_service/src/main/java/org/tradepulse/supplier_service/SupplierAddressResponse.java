package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplierAddress;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierAddressResponse {

    private UUID id;

    private UUID supplierId;

    private SupplierAddress.AddressType addressType;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String county;

    private String country;

    private String postalCode;

    private Double latitude;

    private Double longitude;

    private String contactName;

    private String contactPhone;

    private Boolean primary;

    private Boolean active;

    private Instant createdAt;

    private Instant updatedAt;
}
