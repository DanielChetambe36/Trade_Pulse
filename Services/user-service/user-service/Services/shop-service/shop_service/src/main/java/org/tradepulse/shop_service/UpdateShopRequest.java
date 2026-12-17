package org.tradepulse.shop_service;

import jakarta.validation.constraints.Email;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateShopRequest {

    private String shopName;

    private String description;

    @Email
    private String email;

    private String phone;

    private String category;

    private String logoUrl;

    private String bannerUrl;

    private Double latitude;

    private Double longitude;
}
