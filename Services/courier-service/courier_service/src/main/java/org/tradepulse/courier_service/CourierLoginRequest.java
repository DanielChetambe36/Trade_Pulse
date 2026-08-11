package org.tradepulse.courier_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CourierLoginRequest {

    @Email
    private String email;

    @NotBlank
    private String password;

}
