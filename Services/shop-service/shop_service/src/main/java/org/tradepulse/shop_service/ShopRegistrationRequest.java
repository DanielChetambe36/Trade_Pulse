package org.tradepulse.shop_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopRegistrationRequest {

    @NotNull
    private Long ownerId;

    @NotBlank
    private String shopName;

    @NotBlank
    private String description;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String phone;

    @NotBlank
    private String category;

    private Double latitude;

    private Double longitude;
}
