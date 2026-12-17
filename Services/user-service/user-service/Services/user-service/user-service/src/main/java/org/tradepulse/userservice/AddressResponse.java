package org.tradepulse.userservice;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {

    private UUID id;

    private String fullName;

    private String phoneNumber;

    private String county;

    private String town;

    private String streetAddress;

    private String landmark;

    private String postalCode;

    private Boolean defaultAddress;

}
