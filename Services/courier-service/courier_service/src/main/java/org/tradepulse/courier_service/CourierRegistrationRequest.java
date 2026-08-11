package org.tradepulse.courier_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CourierRegistrationRequest {

    @NotBlank
    private String companyName;

    @NotBlank
    private String contactPerson;

    @Email
    private String email;

    @NotBlank
    private String password;

    private String phoneNumber;

}
