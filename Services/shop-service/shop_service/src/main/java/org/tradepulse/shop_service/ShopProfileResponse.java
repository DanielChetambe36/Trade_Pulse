package org.tradepulse.shop_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopProfileResponse {

    private ShopResponse shop;

    private String verificationStatus;
}
