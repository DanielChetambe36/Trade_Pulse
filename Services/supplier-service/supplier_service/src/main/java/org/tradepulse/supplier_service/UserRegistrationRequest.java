package org.tradepulse.supplier_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phone;

    private String role;
}
