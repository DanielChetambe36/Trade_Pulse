package org.tradepulse.shop_service;

import lombok.*;
import org.tradepulse.shop_service.ShopResponse;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopLoginResponse {

    private String accessToken;

    private String refreshToken;

    private ShopResponse shop;
}
