package org.tradepulse.supplier_service;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationResponse {

    private UUID id;

    private String email;

    private String firstName;

    private String lastName;

    private String role;
}
