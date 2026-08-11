package org.tradepulse.wishlist_service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "services")
public class WishlistProperties {

    /**
     * Product Service Base URL
     */
    private String productServiceUrl;

}
