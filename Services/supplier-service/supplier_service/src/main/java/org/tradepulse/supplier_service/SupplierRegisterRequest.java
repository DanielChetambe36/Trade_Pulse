package org.tradepulse.supplier_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierRegisterRequest {

    @NotBlank(message = "Business name is required")
    @Size(min = 2, max = 150)
    private String businessName;

    @Size(max = 100)
    private String registrationNumber;

    @Size(max = 50)
    private String businessType;

    @Size(max = 1000)
    private String description;

    @NotBlank(message = "Phone number is required")
    @Size(max = 30)
    private String phone;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    @Size(max = 150)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(
            min = 8,
            max = 100,
            message = "Password must be between 8 and 100 characters"
    )
    private String password;

    @Size(max = 255)
    private String website;
}