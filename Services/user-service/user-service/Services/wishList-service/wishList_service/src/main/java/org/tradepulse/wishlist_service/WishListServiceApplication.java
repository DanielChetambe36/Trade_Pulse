package org.tradepulse.wishlist_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(WishlistProperties.class)
public class WishListServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(WishListServiceApplication.class, args);
    }

}
