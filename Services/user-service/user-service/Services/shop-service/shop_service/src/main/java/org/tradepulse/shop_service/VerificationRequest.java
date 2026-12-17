package org.tradepulse.shop_service;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificationRequest {

    @NotBlank
    private String businessRegistrationNumber;

    @NotBlank
    private String taxPin;

    @NotBlank
    private String ownerIdentificationNumber;
}
