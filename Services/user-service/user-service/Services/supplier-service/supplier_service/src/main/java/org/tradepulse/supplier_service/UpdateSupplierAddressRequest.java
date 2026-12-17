package org.tradepulse.supplier_service;

import jakarta.validation.constraints.*;
import lombok.*;
import org.tradepulse.supplier_service.SupplierAddress;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplierAddressRequest {

    private SupplierAddress.AddressType addressType;

    @Size(max = 255)
    private String addressLine1;

    @Size(max = 255)
    private String addressLine2;

    @Size(max = 100)
    private String city;

    @Size(max = 100)
    private String county;

    @Size(max = 100)
    private String country;

    @Size(max = 30)
    private String postalCode;

    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    private Double latitude;

    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    private Double longitude;

    @Size(max = 150)
    private String contactName;

    @Size(max = 30)
    private String contactPhone;

    private Boolean primary;

    private Boolean active;
}
