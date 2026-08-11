package org.tradepulse.shop_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.shop_service.FeignConfig;
import org.tradepulse.shop_service.UserResponse;

@FeignClient(
        name = "user-service",
        configuration = FeignConfig.class
)
public interface UserServiceClient {

    @GetMapping("/api/v1/users/{id}")
    UserResponse getUserById(
            @PathVariable Long id
    );

    @GetMapping("/api/v1/users/me")
    UserResponse getCurrentUser();

    @PutMapping("/api/v1/users/password")
    void changePassword(
            @RequestBody Object request
    );

}
