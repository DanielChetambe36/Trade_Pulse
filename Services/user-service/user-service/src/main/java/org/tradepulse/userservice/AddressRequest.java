package org.tradepulse.userservice;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String county;

    @NotBlank
    private String town;

    @NotBlank
    private String streetAddress;

    private String landmark;

    private String postalCode;

    private Boolean defaultAddress;

}
