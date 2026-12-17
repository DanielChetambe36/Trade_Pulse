package org.tradepulse.shop_service;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateShopRequest {

    @NotNull
    private Long ownerId;

    @NotBlank
    private String shopName;

    @NotBlank
    private String description;

    @Email
    private String email;

    @NotBlank
    private String phone;

    @NotBlank
    private String category;

    private Double latitude;

    private Double longitude;
}
