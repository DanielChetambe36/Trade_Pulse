package org.tradepulse.shop_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopResponse {

    private Long id;

    private Long ownerId;

    private String shopName;

    private String description;

    private String email;

    private String phone;

    private String logoUrl;

    private String bannerUrl;

    private String category;

    private Double rating;

    private Integer totalReviews;

    private Boolean verified;

    private String status;

    private Double latitude;

    private Double longitude;
}
