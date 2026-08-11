package org.tradepulse.shop_service;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopLoginRequest {

    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
