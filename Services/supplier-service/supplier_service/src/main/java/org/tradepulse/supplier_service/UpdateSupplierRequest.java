package org.tradepulse.supplier_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSupplierRequest {

    @Size(max = 150)
    private String businessName;

    @Size(max = 100)
    private String registrationNumber;

    @Size(max = 50)
    private String businessType;

    @Size(max = 1000)
    private String description;

    @Size(max = 30)
    private String phone;

    @Email(message = "Invalid email address")
    @Size(max = 150)
    private String email;

    @Size(max = 255)
    private String website;

    @Size(max = 500)
    private String logoUrl;
}
