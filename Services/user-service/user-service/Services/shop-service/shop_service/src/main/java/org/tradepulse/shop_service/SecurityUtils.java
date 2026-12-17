package org.tradepulse.shop_service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {
    private SecurityUtils() {}
    public static Long getCurrentUserId() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null) {
            throw new RuntimeException(
                    "No authenticated user");
        }

        Shop shop =
                (Shop) authentication.getPrincipal();

        return shop.getOwnerId();
    }

}